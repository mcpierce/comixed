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

package org.comixedproject.repositories;

import com.github.database.rider.core.api.configuration.DBUnit;
import com.github.database.rider.core.api.dataset.DataSet;
import com.github.database.rider.junit5.api.DBRider;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import org.comixedproject.repositories.rider.YesterdayTimestampReplacer;

@DBRider
@DataSet("test-dataset.json")
@DBUnit(replacers = YesterdayTimestampReplacer.class)
public abstract class AbstractRepositoryTest {
  protected Date doGetTargetDateAndTime(final String dateString) {
    return this.doGetTargetDateAndTime(dateString, ZoneOffset.UTC);
  }

  protected Date doGetTargetDateAndTime(final String dateString, final ZoneOffset zoneOffset) {
    return Date.from(
        LocalDateTime.parse(dateString, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))
            .toInstant(zoneOffset));
  }
}
