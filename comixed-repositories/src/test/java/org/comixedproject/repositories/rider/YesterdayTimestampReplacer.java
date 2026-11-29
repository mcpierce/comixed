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

package org.comixedproject.repositories.rider;

import com.github.database.rider.core.replacers.Replacer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.dbunit.dataset.ReplacementDataSet;

public class YesterdayTimestampReplacer implements Replacer {

  public static final String TIMESTAMP_FORMAT = "yyyy-MM-dd HH:mm:ss";

  @Override
  public void addReplacements(ReplacementDataSet dataSet) {
    dataSet.addReplacementSubstring(
        "[LAST_MONTH_TIMESTAMP]",
        LocalDateTime.now().minusMonths(1).format(DateTimeFormatter.ofPattern(TIMESTAMP_FORMAT)));
    dataSet.addReplacementSubstring(
        "[YESTERDAY_TIMESTAMP]",
        LocalDateTime.now().minusDays(1).format(DateTimeFormatter.ofPattern(TIMESTAMP_FORMAT)));
  }
}
