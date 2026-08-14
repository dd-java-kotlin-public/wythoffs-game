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
 * Coordinates game flow between the model, player strategies, and presentation layer.
 *
 * <p>Controller classes own application workflow: prompting the current player, passing decisions
 * to the model session, handling recoverable errors, and reporting the outcome.</p>
 */
@NullMarked
package edu.cnm.deepdive.wythoff.controller;

import org.jspecify.annotations.NullMarked;
