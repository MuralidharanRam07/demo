package com.example.SpringOauth2Demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Public URL
    @GetMapping("/")
    public String hello() {
        return """
                <html>
                <head>
                    <title>Public Page</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background-color: #f0f8ff;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            height: 100vh;
                        }
                        .card {
                            background-color: #fff;
                            padding: 40px;
                            border-radius: 12px;
                            box-shadow: 0 4px 12px rgba(0,0,0,0.2);
                            text-align: center;
                        }
                        .name {
                            font-size: 24px;
                            font-weight: bold;
                            margin-bottom: 15px;
                        }
                        .quote {
                            font-size: 18px;
                            font-style: italic;
                            color: #555;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <div class="name">Guest</div>
                        <div class="quote">"Welcome to Google Login (Public Page)"</div>
                    </div>
                </body>
                </html>
                """;
    }

    // Secure URL 1
    @GetMapping("/home")
    public String home() {
        return """
                <html>
                <head>
                    <title>Home Page</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background-color: #fff3e0;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            height: 100vh;
                        }
                        .card {
                            background-color: #fff;
                            padding: 40px;
                            border-radius: 12px;
                            box-shadow: 0 4px 12px rgba(0,0,0,0.2);
                            text-align: center;
                        }
                        .name {
                            font-size: 24px;
                            font-weight: bold;
                            margin-bottom: 15px;
                        }
                        .quote {
                            font-size: 18px;
                            font-style: italic;
                            color: #555;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <div class="name">Murali Ram</div>
                        <div class="quote">"All The Best For Your Examination (Secure Page)"</div>
                    </div>
                </body>
                </html>
                """;
    }

    // Secure URL 2
    @GetMapping("/profile")
    public String profile() {
        return """
                <html>
                <head>
                    <title>Profile Page</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background-color: #e0f7fa;
                            display: flex;
                            justify-content: center;
                            align-items: center;
                            height: 100vh;
                        }
                        .card {
                            background-color: #fff;
                            padding: 40px;
                            border-radius: 12px;
                            box-shadow: 0 4px 12px rgba(0,0,0,0.2);
                            text-align: center;
                        }
                        .name {
                            font-size: 24px;
                            font-weight: bold;
                            margin-bottom: 15px;
                        }
                        .quote {
                            font-size: 18px;
                            font-style: italic;
                            color: #555;
                        }
                    </style>
                </head>
                <body>
                    <div class="card">
                        <div class="name">Murali Ram</div>
                        <div class="quote">"This is your profile page (Secure Page)"</div>
                    </div>
                </body>
                </html>
                """;
    }
}
