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
package edu.cnm.deepdive.wythoff.model;

/**
 * Player identity in a Wythoff's Game session.
 */
public enum Player {

  /**
   * First player to act in a game session.
   */
  PLAYER_1,

  /**
   * Second player to act in a game session.
   */
  PLAYER_2;

  /**
   * Returns the other player.
   *
   * @return opponent of this player.
   */
  public Player opponent() {
    return switch (this) {
      case PLAYER_1 -> PLAYER_2;
      case PLAYER_2 -> PLAYER_1;
    };
  }

}
