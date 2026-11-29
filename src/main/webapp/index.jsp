<%--
  Created by IntelliJ IDEA.
  User: RUDRA
  Date: 11-11-2026
  Time: 11:44
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title><c:out value="${album.title}"/></title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body <c:if test="${wall}">data-wall="true"</c:if>>

<%-- The cover is printed ONCE here as a CSS variable (--cover).
     The record label and the album card both use var(--cover) in style.css.
     If the album has no cover, the variable is simply not set. --%>
<div class="page"
     <c:if test="${not empty album.coverBase64}">
       style="--cover: url('data:${album.coverType};base64,${album.coverBase64}')"
     </c:if>
>

  <!-- ******************* LEFT COLUMN ******************* -->
  <div class="left">

  <div class="stage">
    <div class="record-wrap">
      <div class="record">
        <div class="record-label"></div>
      </div>
      <div class="tonearm">
        <div class="tonearm-arm">
          <div class="tonearm-head"></div>
        </div>
      </div>
    </div>
    <c:if test="${not empty album.description}">
        <button type="button" id="notesToggle" class="notes-toggle"
                aria-expanded="false" aria-controls="notesPanel">Liner notes</button>
        <aside id="notesPanel" class="notes-panel" aria-label="Liner notes">
          <h2>Liner notes</h2>
          <div class="notes-text"><c:out value="${album.description}"/></div>
        </aside>
      </c:if>
    </div>
    <div class="now-playing">
      Now playing: <span id="nowPlaying"></span>
    </div>
    <div class="seek">
    <span id="timeNow">0:00</span>
    <input type="range" id="seekBar" min="0" max="1000" value="0" step="1" aria-label="Seek">
    <span id="timeTotal">0:00</span>
    </div>
    <div class="controls">
      <button id="prevBtn">Previous</button>
      <button id="playBtn">Play</button>
      <button id="nextBtn">Next</button>
    </div>

    <div class="lyrics-box" id="lyricsBox"> </div>
  </div>

  <!-- ******************* RIGHT COLUMN ******************* -->
  <div class="right">

    <div class="album-card">
      <div class="album-art"></div>
      <div class="album-info">
        <h1><c:out value="${album.title}"/></h1>
        <h2><c:out value="${album.artist}"/></h2>
      </div>
    </div>

    <div class="tracklist-box">
      <c:set var="trackCount" value="${fn:length(tracks)}" />
      <c:choose>
          <c:when test="${trackCount <= 7}">
              <c:set var="gridClass" value="cols-1" />
          </c:when>
          <c:when test="${trackCount <= 16}">
              <c:set var="gridClass" value="cols-2" />
          </c:when>
          <c:otherwise>
              <c:set var="gridClass" value="cols-3" />
          </c:otherwise>
      </c:choose>
      <ul id="tracklist" class="track-list ${gridClass}" data-token="<c:out value='${token}'/>">
        <c:forEach var="t" items="${tracks}">
          <li data-id="${t.id}" data-title="<c:out value='${t.title}'/>">
            <c:if test="${not empty t.durationSeconds}"><span class="dur" data-seconds="${t.durationSeconds}"></span></c:if>
            <c:out value="${t.trackNumber}"/>. <c:out value="${t.title}"/>
          </li>
        </c:forEach>
      </ul>
    </div>
  </div>
</div>
<div id="lyricsStore" hidden>
  <c:forEach var="t" items="${tracks}">
    <div id="lyrics-${t.id}"><c:out value="${t.lyrics}"/></div>
    <div id="lrc-${t.id}"><c:out value="${t.lyricsLrc}"/></div>
  </c:forEach>
</div>
<c:if test="${wall}">
  <div id="wallStart" class="wall-start">
    <button type="button" id="wallStartBtn">Start wall</button>
  </div>
</c:if>
<audio id="player"></audio>
<script src="js/script.js"></script>
</body>
</html>

