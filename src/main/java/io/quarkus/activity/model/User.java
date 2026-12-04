package io.quarkus.activity.model;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record User(String login, String name, String url, String avatarUrl) {
}
