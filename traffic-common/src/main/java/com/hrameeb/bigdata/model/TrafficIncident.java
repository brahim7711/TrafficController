package com.hrameeb.bigdata.model;

public record TrafficIncident(
      String roadId,
      Coordinate coordinate,
      String timestamp,
      IncidentType incidentType,
      int severity)
    {
}
