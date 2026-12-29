/*
 * Copyright (C) 2026 OpenKeeper
 *
 * OpenKeeper is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * OpenKeeper is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with OpenKeeper.  If not, see <http://www.gnu.org/licenses/>.
 */
package toniarts.openkeeper.tools.convert.map;

import java.util.List;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GameLevelCreatureIdsTest {

    @Test
    void levelOneIncludesPortalAndPartyCreaturesInFileOrder() {
        GameLevel level = new GameLevel();
        level.setCreatureOnLevelEntries(new int[]{0x0058d401, 0x0058d407, 0x0058d41d, 0x0058d40e});

        assertEquals(List.of((short) 1, (short) 7, (short) 29, (short) 14), level.getCreatureIdsOnLevel());
    }

    @Test
    void skipsEmptySlotsAndTreatsIdsAsUnsignedBytes() {
        GameLevel level = new GameLevel();
        level.setCreatureOnLevelEntries(new int[]{0x123400, 0xffff0080, 0, 0xff});

        assertEquals(List.of((short) 128, (short) 255), level.getCreatureIdsOnLevel());
    }
}
