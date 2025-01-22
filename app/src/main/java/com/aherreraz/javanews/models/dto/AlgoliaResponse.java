package com.aherreraz.javanews.models.dto;

import java.util.List;

public record AlgoliaResponse(List<AlgoliaHit> hits) {}
