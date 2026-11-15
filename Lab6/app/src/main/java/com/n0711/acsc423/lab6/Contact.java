package com.n0711.acsc423.lab6;

final class Contact {
    final String name;
    final boolean online;

    Contact(int number, boolean online) {
        this.name = "Person " + number;
        this.online = online;
    }
}
