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
package io.gravitee.cockpit.api.command.websocket;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.gravitee.cockpit.api.command.v1.CockpitCommandType;
import io.gravitee.cockpit.api.command.v1.aihub.AiHubCommand;
import io.gravitee.cockpit.api.command.v1.aihub.AiHubCommandPayload;
import io.gravitee.cockpit.api.command.v1.aihub.AiHubReply;
import io.gravitee.exchange.api.command.CommandStatus;
import io.gravitee.exchange.api.websocket.protocol.ProtocolVersion;
import org.junit.jupiter.api.Test;

class CockpitExchangeSerDeTest {

  private final CockpitExchangeSerDe serDe = new CockpitExchangeSerDe(
    new ObjectMapper()
  );

  @Test
  void should_read_back_an_ai_hub_command_with_its_ai_gate_token()
    throws Exception {
    var payload = AiHubCommandPayload.builder()
      .organizationId("org-id")
      .environmentId("env-id")
      .userId("user-id")
      .aiGateToken("ai-gate-token-value")
      .build();
    var sent = new AiHubCommand(payload);

    AiHubCommand received = serDe.deserializeAsCommand(
      ProtocolVersion.V1,
      CockpitCommandType.AI_HUB.name(),
      serDe.serialize(ProtocolVersion.V1, sent)
    );

    assertThat(received.getId()).isEqualTo(sent.getId());
    assertThat(received.getPayload()).isEqualTo(payload);
  }

  @Test
  void should_read_back_a_succeeded_ai_hub_reply() throws Exception {
    var sent = new AiHubReply("command-id", CommandStatus.SUCCEEDED);

    AiHubReply received = serDe.deserializeAsReply(
      ProtocolVersion.V1,
      CockpitCommandType.AI_HUB.name(),
      serDe.serialize(ProtocolVersion.V1, sent)
    );

    assertThat(received.getCommandId()).isEqualTo("command-id");
    assertThat(received.getCommandStatus()).isEqualTo(CommandStatus.SUCCEEDED);
  }

  @Test
  void should_read_back_a_failed_ai_hub_reply_with_its_error_details()
    throws Exception {
    var sent = new AiHubReply("command-id", "No Singularitee Cloud configured");

    AiHubReply received = serDe.deserializeAsReply(
      ProtocolVersion.V1,
      CockpitCommandType.AI_HUB.name(),
      serDe.serialize(ProtocolVersion.V1, sent)
    );

    assertThat(received.getCommandId()).isEqualTo("command-id");
    assertThat(received.getCommandStatus()).isEqualTo(CommandStatus.ERROR);
    assertThat(received.getErrorDetails()).isEqualTo(
      "No Singularitee Cloud configured"
    );
  }
}
