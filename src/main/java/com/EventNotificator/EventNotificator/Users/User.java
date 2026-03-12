package com.EventNotificator.EventNotificator.Users;

public record User (

        Long id,
        String login,
        String password,
        Integer age,
        Role role

) {

}
