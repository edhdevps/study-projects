-- Lab 6 - CST8288 - OOP with Design Patterns
-- Student: 041217885
-- Database: lab6_041217885
-- Run this file in MySQL before deploying the application.

CREATE DATABASE IF NOT EXISTS lab6_041217885
    DEFAULT CHARACTER SET utf8
    COLLATE utf8_unicode_ci;

USE lab6_041217885;

CREATE TABLE IF NOT EXISTS logs (
    uuid          CHAR(40)     NOT NULL PRIMARY KEY,
    title         CHAR(128),
    content       TEXT,
    createTimestamp DATETIME   DEFAULT CURRENT_TIMESTAMP
);
