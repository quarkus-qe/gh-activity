package io.quarkus.activity.model;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.Instant;

@RegisterForReflection
public record ActivityEntry(Instant created, String repository, String url, String state) {
}
