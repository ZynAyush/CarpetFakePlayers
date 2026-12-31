package dev.zynayush.carpetfakeplayers.util;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Fetches signed Mojang skin textures for an account by username. */
public final class SkinTextureFetcher {
    private static final HttpClient HTTP = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(8)).followRedirects(HttpClient.Redirect.NORMAL).build();
    private static final Pattern ID = Pattern.compile("\\\"id\\\"\\s*:\\s*\\\"([0-9a-fA-F]{32})\\\"");
    private static final Pattern TEXTURE_VALUE = Pattern.compile("\\\"value\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"");
    private static final Pattern TEXTURE_SIGNATURE = Pattern.compile("\\\"signature\\\"\\s*:\\s*\\\"([^\\\"]+)\\\"");

    private SkinTextureFetcher() {}

    public static PropertyMap fetch(String username) throws IOException, InterruptedException {
        if (username == null || !username.matches("[A-Za-z0-9_]{1,16}")) {
            throw new IOException("Invalid Minecraft username.");
        }
        String encodedName = java.net.URLEncoder.encode(username, java.nio.charset.StandardCharsets.UTF_8);
        String lookup = get("https://api.mojang.com/users/profiles/minecraft/" + encodedName);
        Matcher idMatcher = ID.matcher(lookup);
        if (!idMatcher.find()) throw new IOException("No Mojang account was found for '" + username + "'.");

        String profile = get("https://sessionserver.mojang.com/session/minecraft/profile/" + idMatcher.group(1) + "?unsigned=false");
        Matcher valueMatcher = TEXTURE_VALUE.matcher(profile);
        Matcher signatureMatcher = TEXTURE_SIGNATURE.matcher(profile);
        if (!valueMatcher.find()) throw new IOException("That account does not have a public skin texture.");

        // Build the mutable backing multimap first, then wrap it in PropertyMap.
        // Some Authlib versions expose PropertyMap as a read-only wrapper after
        // construction, so calling put() on the wrapper can throw
        // UnsupportedOperationException at runtime.
        Multimap<String, Property> textureProperties = HashMultimap.create();
        if (signatureMatcher.find()) {
            textureProperties.put("textures", new Property("textures", valueMatcher.group(1), signatureMatcher.group(1)));
        } else {
            textureProperties.put("textures", new Property("textures", valueMatcher.group(1)));
        }
        return new PropertyMap(textureProperties);
    }

    private static String get(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(12))
                .header("User-Agent", "Carpet-Fake-Players/26.4")
                .header("Accept", "application/json")
                .GET().build();
        HttpResponse<String> response = HTTP.send(request, HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() == 204 || response.statusCode() == 404) return "";
        if (response.statusCode() != 200) {
            throw new IOException("Mojang skin lookup returned HTTP " + response.statusCode() + ".");
        }
        return response.body();
    }
}
