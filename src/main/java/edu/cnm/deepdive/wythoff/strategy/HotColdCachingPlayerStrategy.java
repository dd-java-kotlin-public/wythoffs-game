/*
 *  Copyright 2026 CNM Ingenuity, Inc.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package edu.cnm.deepdive.wythoff.strategy;

import edu.cnm.deepdive.wythoff.model.BoardPosition;

/**
 * {@link HotColdPlayerStrategy} that caches computed position classifications.
 */
public class HotColdCachingPlayerStrategy extends HotColdPlayerStrategy {

  /**
   * Creates an instance using the specified display name.
   *
   * @param name player display name.
   */
  public HotColdCachingPlayerStrategy(String name) {
    super(name);
  }

  @Override
  protected boolean isCold(BoardPosition position) {
    // TODO Check for position's hot/cold value in cache; if so, use cached value.
    return super.isCold(position);
    // TODO Add hot/cold value for position to cache.
  }

}
