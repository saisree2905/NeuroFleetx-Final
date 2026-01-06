package com.neurofleetx.service;

public class ChatbotService {

    public static String getReply(String message) {
        message = message.toLowerCase();

        // Greeting
        if (message.contains("hello") || message.contains("hi") || message.contains("hey")) {
            return "👋 Hello! Welcome to NeuroFleetX Passenger Support. How can I assist you today?";
        }

        // ETA explanation
        if (message.contains("eta")) {
            return "⏱ ETA (Estimated Time of Arrival) indicates how long your bus may take to reach your stop. "
                 + "It is calculated using distance, average speed, and traffic conditions.";
        }

        // Live tracking
        if (message.contains("track") || message.contains("location")) {
            return "📍 You can track your bus in real time from the Live Tracking page.\n\n"
                 + "👉 Go to: /dashboard/passenger/live-tracking\n\n"
                 + "Live tracking is available only after booking a ticket.";
        }

        // No booking case
        if (message.contains("not booked") || message.contains("no booking")) {
            return "ℹ️ It looks like you haven’t booked a ticket yet.\n\n"
                 + "👉 Book a ticket here: /dashboard/passenger/book-ticket\n\n"
                 + "Once booked, you’ll be able to see ETA and live tracking.";
        }

        // Bus info
        if (message.contains("bus")) {
            return "🚌 Bus details such as number, route, and status are shown on your dashboard "
                 + "after selecting a booked trip.";
        }

        // Route info
        if (message.contains("route")) {
            return "🛣️ Route information (stops, timings, distance) is available during ticket booking "
                 + "and under your trip details.";
        }

        // Stop info
        if (message.contains("stop")) {
            return "🚏 Bus stops and arrival timings are displayed once you select a route during booking.";
        }

        // Login help
        if (message.contains("login")) {
            return "🔐 To log in, use your registered email and password.\n\n"
                 + "👉 Login page: /login";
        }

        // Support
        if (message.contains("support") || message.contains("help") || message.contains("contact")) {
            return "📞 Need help?\n\n"
                 + "Email: neurofleetx@gmail.com\n"
                 + "Phone: 9876543210\n\n"
                 + "Our support team will assist you with bookings and tracking.";
        }

        // Default fallback
        return "🤖 I can help you with ETA, live tracking, booking tickets, routes, or support information. "
             + "Please try asking something related to these topics.";
    }
}
