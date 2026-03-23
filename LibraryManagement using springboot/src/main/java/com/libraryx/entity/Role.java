package com.libraryx.entity;

/**
 * Roles supported by LibraryX.
 * SUPER_ADMIN → full control
 * ADMIN       → manage books, issue/return
 * USER        → view own issued books
 */
public enum Role {
    SUPER_ADMIN,
    ADMIN,
    USER
}
