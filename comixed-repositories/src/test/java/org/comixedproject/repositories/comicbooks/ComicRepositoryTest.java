/*
 * ComiXed - A digital comic book library management application.
 * Copyright (C) 2026, The ComiXed Project
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program. If not, see <http://www.gnu.org/licenses>
 */

package org.comixedproject.repositories.comicbooks;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.comixedproject.model.comicbooks.Comic;
import org.comixedproject.model.comicbooks.ComicTagType;
import org.comixedproject.repositories.AbstractRepositoryTest;
import org.comixedproject.repositories.RepositoryTestApp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.test.context.ContextConfiguration;

@DataJpaTest
@ContextConfiguration(classes = RepositoryTestApp.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class ComicRepositoryTest extends AbstractRepositoryTest {
  public static final int TEST_TOTAL_COMICS = 3;
  private static final String TEST_COVER_DATE = "2025-11-29 09:21:00";
  private static final String TEST_EMAIL = "reader@comixedproject.org";
  public static final String TEST_UNREAD_PUBLISHER = "The Unread Publisher";
  private static final String TEST_UNREAD_SERIES = "The Unread Series";
  private static final String TEST_UNREAD_VOLUME = "2025";
  public static final int TEST_UNREAD_COVER_YEAR = 2025;
  private static final String TEST_UNREAD_COVER_WEEK = "2025-11-29 00:00:00";

  private static final String TEST_READ_PUBLISHER = "The Read Publisher";
  private static final String TEST_READ_SERIES = "The Read Series";
  private static final String TEST_READ_VOLUME = "2024";
  public static final int TEST_READ_COVER_YEAR = 2026;
  private static final String TEST_READ_COVER_WEEK = "2026-11-29 00:00:00";

  public static final String TEST_OTHER_PUBLISHER = "The Other Publisher";
  private static final String TEST_OTHER_SERIES = "The Other Series";
  private static final String TEST_OTHER_VOLUME = "2023";
  private static final Integer TEST_OTHER_COVER_YEAR = 2024;
  private static final String TEST_OTHER_COVER_WEEK = "2024-11-25 00:00:00";

  private static final ComicTagType TEST_TAG_TYPE = ComicTagType.STORY;
  private static final String TEST_UNREAD_TAG_VALUE = "Unread Story";
  private static final String TEST_READ_TAG_VALUE = "Read Story";
  public static final ZoneOffset TEST_ZONE_ID =
      ZoneId.systemDefault().getRules().getOffset(Instant.now());

  @Autowired private ComicRepository repository;

  @Test
  void getAllIds() {
    final Set<Long> result = repository.getAllIds();

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertEquals(TEST_TOTAL_COMICS, result.size());
  }

  @Test
  void getAllCoverDates() {
    final Set<Date> result = repository.getAllCoverDates();

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertEquals(TEST_TOTAL_COMICS, result.size());
  }

  @Test
  void getAllUnreadComicsForCoverDate() {
    final List<Comic> result =
        repository.getAllUnreadComicsForCoverDate(
            this.doGetTargetDateAndTime(TEST_COVER_DATE), TEST_EMAIL);

    assertNotNull(result);
    assertEquals(1, result.size());
  }

  @Test
  void getAllComicsForCoverDate() {
    final List<Comic> result =
        repository.getAllComicsForCoverDate(this.doGetTargetDateAndTime(TEST_COVER_DATE));

    assertNotNull(result);
    assertEquals(1, result.size());
  }

  @Test
  void getAllUnreadPublishers() {
    final Set<String> result = repository.getAllUnreadPublishers(TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_PUBLISHER));
  }

  @Test
  void getAllPublishers() {
    final Set<String> result = repository.getAllPublishers();

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_READ_PUBLISHER));
    assertTrue(result.contains(TEST_UNREAD_PUBLISHER));
    assertTrue(result.contains(TEST_OTHER_PUBLISHER));
  }

  @Test
  void getAllUnreadSeriesForPublisher() {
    final Set<String> result =
        repository.getAllUnreadSeriesForPublisher(TEST_UNREAD_PUBLISHER, TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_SERIES));
  }

  @Test
  void getAllSeriesForPublisher() {
    final Set<String> result = repository.getAllSeriesForPublisher(TEST_READ_PUBLISHER);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_READ_SERIES));
  }

  @Test
  void getAllUnreadVolumesForPublisherAndSeries() {
    final Set<String> result =
        repository.getAllUnreadVolumesForPublisherAndSeries(
            TEST_UNREAD_PUBLISHER, TEST_UNREAD_SERIES, TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_VOLUME));
  }

  @Test
  void getAllVolumesForPublisherAndSeries() {
    final Set<String> result =
        repository.getAllVolumesForPublisherAndSeries(TEST_UNREAD_PUBLISHER, TEST_UNREAD_SERIES);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_VOLUME));
  }

  @Test
  void getAllUnreadSeries() {
    final Set<String> result = repository.getAllUnreadSeries(TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_SERIES));
  }

  @Test
  void getAllSeries() {
    final Set<String> result = repository.getAllSeries();

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_SERIES));
    assertTrue(result.contains(TEST_READ_SERIES));
    assertTrue(result.contains(TEST_OTHER_SERIES));
  }

  @Test
  void getAllUnreadPublishersForSeries() {
    final Set<String> result =
        repository.getAllUnreadPublishersForSeries(TEST_UNREAD_SERIES, TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_PUBLISHER));
  }

  @Test
  void getAllPublishersForSeries() {
    final Set<String> result = repository.getAllPublishersForSeries(TEST_OTHER_SERIES);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_OTHER_PUBLISHER));
  }

  @Test
  void getAllUnreadForPublisherAndSeriesAndVolume() {
    final List<Comic> result =
        repository.getAllUnreadForPublisherAndSeriesAndVolume(
            TEST_UNREAD_PUBLISHER, TEST_UNREAD_SERIES, TEST_UNREAD_VOLUME, TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.stream().map(Comic::getPublisher).toList().contains(TEST_UNREAD_PUBLISHER));
    assertTrue(result.stream().map(Comic::getSeries).toList().contains(TEST_UNREAD_SERIES));
    assertTrue(result.stream().map(Comic::getVolume).toList().contains(TEST_UNREAD_VOLUME));
  }

  @Test
  void getAllForPublisherAndSeriesAndVolume() {
    final List<Comic> result =
        repository.getAllForPublisherAndSeriesAndVolume(
            TEST_OTHER_PUBLISHER, TEST_OTHER_SERIES, TEST_OTHER_VOLUME);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.stream().map(Comic::getPublisher).toList().contains(TEST_OTHER_PUBLISHER));
    assertTrue(result.stream().map(Comic::getSeries).toList().contains(TEST_OTHER_SERIES));
    assertTrue(result.stream().map(Comic::getVolume).toList().contains(TEST_OTHER_VOLUME));
  }

  @Test
  void getAllUnreadValuesForTagType() {
    final Set<String> result = repository.getAllUnreadValuesForTagType(TEST_TAG_TYPE, TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_TAG_VALUE));
  }

  @Test
  void getAllValuesForTagType() {
    final Set<String> result = repository.getAllValuesForTagType(TEST_TAG_TYPE);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_TAG_VALUE));
    assertTrue(result.contains(TEST_READ_TAG_VALUE));
  }

  @Test
  void getAllUnreadYears() {
    final Set<Integer> result = repository.getAllUnreadYears(TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_UNREAD_COVER_YEAR));
  }

  @Test
  void getAllYears() {
    final Set<Integer> result = repository.getAllYears();

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(TEST_READ_COVER_YEAR));
    assertTrue(result.contains(TEST_OTHER_COVER_YEAR));
    assertTrue(result.contains(TEST_UNREAD_COVER_YEAR));
  }

  @Test
  void getAllUnreadWeeksForYear() {
    final Set<Date> result =
        repository.getAllUnreadWeeksForYear(TEST_UNREAD_COVER_YEAR, TEST_EMAIL);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertTrue(result.contains(this.doGetTargetDateAndTime(TEST_UNREAD_COVER_WEEK, TEST_ZONE_ID)));
  }

  @Test
  void getAllWeeksForYear() {
    final Set<Date> result = repository.getAllWeeksForYear(TEST_READ_COVER_YEAR);

    assertNotNull(result);
    assertFalse(result.isEmpty());
    assertEquals(1, result.size());
    assertTrue(result.contains(this.doGetTargetDateAndTime(TEST_READ_COVER_WEEK, TEST_ZONE_ID)));
  }
}
