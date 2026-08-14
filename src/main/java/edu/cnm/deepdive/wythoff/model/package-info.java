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
/**
 * Domain model objects for Wythoff's Game.
 *
 * <p>Model classes represent board positions, moves, players, turn state, and one playable session
 * with its state history. Value types validate game rules and produce new values instead of
 * mutating existing instances.</p>
 */
@NullMarked
package edu.cnm.deepdive.wythoff.model;

import org.jspecify.annotations.NullMarked;
