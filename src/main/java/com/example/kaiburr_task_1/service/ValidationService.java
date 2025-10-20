package com.example.kaiburr_task_1.service;

import org.springframework.stereotype.Service;

@Service
public class ValidationService {

    private static final String[] FORBIDDEN_COMMANDS = {
        "rm", "mv", "curl", "wget", "kubectl", ";", "&&", "|"
    };

    public boolean isCommandSafe(String command) {
        if (command == null || command.isBlank()) {
            return false;
        }
        String lowerCaseCommand = command.toLowerCase();
        for (String forbidden : FORBIDDEN_COMMANDS) {
            if (lowerCaseCommand.contains(forbidden)) {
                return false;
            }
        }
        return true;
    }
}