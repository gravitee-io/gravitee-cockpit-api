/*
 * Copyright © 2015 The Gravitee team (http://gravitee.io)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.gravitee.cockpit.api.command.v1;

/**
 * @author Guillaume LAMIRAND (guillaume.lamirand at graviteesource.com)
 * @author GraviteeSource Team
 */
public enum CockpitCommandType {
  AI_HUB,
  BRIDGE,
  SCORING_REQUEST,
  SCORING_RESPONSE,
  DEPLOY_MODEL,
  DELETE_MEMBERSHIP,
  DELETE_ENVIRONMENT,
  DELETE_ORGANIZATION,
  DELETE_TARGET_TOKEN,
  DISABLE_ENVIRONMENT,
  DISABLE_ORGANIZATION,
  ENVIRONMENT,
  HELLO,
  INSTALLATION,
  MEMBERSHIP,
  NODE,
  NODE_HEALTHCHECK,
  ORGANIZATION,
  USER,
  UNLINK_INSTALLATION,
  V4_API,
  SPEC_GEN_REQUEST,
  SPEC_GEN_RESPONSE,
  TARGET_TOKEN,
  EL,
  EL_GEN_FEEDBACK,
}
