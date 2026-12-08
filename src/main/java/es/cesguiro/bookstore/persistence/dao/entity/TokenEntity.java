package es.cesguiro.bookstore.persistence.dao.entity;

import java.time.Instant;

public record TokenEntity(String hash, String type, String familyId, long userId,
                          Instant expiresAt, boolean consumed) {}
