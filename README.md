# Vinyl Wall

A QR code on a poster opens a vinyl-style web player: spinning record, tonearm, album art, tracklist, seek bar, synced lyrics and liner notes. Audio and cover art are stored in MySQL and streamed by a Java servlet. Built as a wall-decoration project for the home network.

![Player screenshot](docs/Screenshot.png)
![Player blueprint](docs/blueprint.png)

## Features

- Play/pause, next/previous, seek bar, auto-advance, track durations
- Spinning record with a tonearm that follows song progress
- Synced lyrics (`.lrc`), plain lyrics, and album liner notes panel
- Media Session (lock-screen controls), Wake Lock, next-track preload
- Unguessable token URLs, with an ownership check on every audio request
- HTTP Range streaming (seeking works) and an in-memory LRU track cache
- Wall mode: a laptop tab plays whatever poster is scanned (`/wall`, `/scan`)
- QR code generator for the posters

## Stack

Java 17, Maven (WAR), Servlet + JSP + JSTL (Jakarta), Tomcat 10.1,
JDBC with the DAO pattern, MySQL/MariaDB, plain HTML, CSS and JavaScript.

## Setup

1. Start MySQL (XAMPP is fine, Apache is not needed).
2. In `my.ini`, under `[mysqld]`, set `max_allowed_packet=64M`.
3. Create the `vinyl_wall` database and import `database/schema.sql`.
4. Copy `src/main/resources/db.properties.example` to `db.properties` and fill in your values.
5. Prepare an album folder (see below) and run `util.MediaLoader` once.
   It prints the album's token URL.
6. Deploy to Tomcat 10.1 (IntelliJ Smart Tomcat, context path `/vinly-on-wall`).
7. Open `http://localhost:8080/vinly-on-wall/player?token=<token>`.

## Media folder layout

    C:\vinyl-media\<album>\
        cover.jpg
        01-Title.mp3
        01-Title.txt        (optional, plain lyrics)
        01-Title.lrc        (optional, synced lyrics)
        description.txt     (optional, liner notes)

## Wall mode and QR codes

1. Open `http://localhost:8080/vinly-on-wall/wall?token=<token>` once and click **Start wall**.
2. Set `BASE_URL` in `util.QrGenerator` to `http://<laptop-ip>:8080/vinly-on-wall` and run it.
3. A scan of `/scan?token=<token>` plays on the wall if it is open, otherwise on the phone.

## Copyright

The audio, cover art and lyrics are commercial and stay private. They live only in
the database and in a folder outside this repository. Do not commit them.

