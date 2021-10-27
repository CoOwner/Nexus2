package com.hyzeria.hub.command;

import com.hyzeria.hub.Hub;
import com.hyzeria.hub.util.Color;
import com.hyzeria.hub.util.ConnectionBuilder;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

public class RegisterCommand implements TabExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) return true;
        Player player = (Player) sender;

        if (args.length > 0) {
            boolean valid = args[0].contains("@") && args[0].split("@").length == 2 && args[0].split("@")[1].contains(".");

            if (!valid) {
                player.sendMessage(Color.translate("&cThe email you provided was invalid."));
                return true;
            }

            String horseShit = "";

            try {
                HttpURLConnection urlConnection = (HttpURLConnection) new URL("https://mine.rip/api/v1/userExist?auth=ngmCGP6NC56rkREJ&uuid=" + player.getUniqueId().toString()).openConnection();
                urlConnection.setRequestMethod("POST");
                urlConnection.setRequestProperty("User-Agent", ConnectionBuilder.USER_AGENT);

                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()))) {
                    while (bufferedReader.ready())
                        horseShit += bufferedReader.readLine();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            String horseShit2 = "";

            try {
                HttpURLConnection urlConnection = (HttpURLConnection) new URL("https://mine.rip/api/v1/emailExist?auth=ngmCGP6NC56rkREJ&email=" + args[0]).openConnection();
                urlConnection.setRequestMethod("POST");
                urlConnection.setRequestProperty("User-Agent", ConnectionBuilder.USER_AGENT);

                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()))) {
                    while (bufferedReader.ready())
                        horseShit2 += bufferedReader.readLine();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (horseShit.equals("exists")) {
                player.sendMessage(Color.translate("&cYou already have an account!"));
                return true;
            }

            if (horseShit2.equals("exists")) {
                player.sendMessage(Color.translate("&cThat email is already registered!"));
                return true;
            }

            String horseShit3 = "";

            try {
                HttpURLConnection urlConnection = (HttpURLConnection) new URL(String.format("https://mine.rip/api/v1/access?auth=%s&email=%s&user=%s&id=%s",
                        "ngmCGP6NC56rkREJ",
                        args[0],
                        player.getName(),
                        player.getUniqueId().toString())).openConnection();
                urlConnection.setRequestMethod("POST");
                urlConnection.setRequestProperty("User-Agent", ConnectionBuilder.USER_AGENT);

                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(urlConnection.getInputStream()))) {
                    while (bufferedReader.ready())
                        horseShit3 += bufferedReader.readLine();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }


            if (horseShit3.equals("success")) {
                player.sendMessage(Color.translate("&aSuccess! Check your email."));
            } else player.sendMessage(Color.translate("&cThe server returned an error. Please contact an Administrator!"));
        } else sender.sendMessage(Color.translate("&cUsage: /register (email)"));

        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return Collections.emptyList();
    }
}