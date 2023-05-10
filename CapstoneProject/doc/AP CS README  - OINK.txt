Porky Pursuit 
Authors: Tyler Ly, Matthew Ng, Larry Ji
Revision: 5/8/2023 (Update this as we develop this doc)


Introduction: 
In our game, piggies play a game of tag with the farmers[a], who want to brutally eat the piggies. If you are a piggy you have to run away and if you are a farmer you have to chase down your meal.[b][c] The farmer wins by touching the pig, and the pigs win by hiding for a certain amount of time, shown in a timer during the game. [d]The farmer also has abilities to get through obstacles that the piggy is hiding behind, while the piggy has abilities to help hide from the farmer. Each ability has a cooldown timer before it can be used again.


[e]
The game is 2D with a birds eye view. 


Instructions:
wasd to move
Number keys to activate abilities
Mouse to aim certain abilities
Mouse to navigate menus


Features List (THE ONLY SECTION THAT CANNOT CHANGE LATER):
Must-have Features:
[These are features that we agree you will definitely have by the project due date. A good final project would have all of these completed. At least 5 are required. Each feature should be fully described (at least a few full sentences for each)]
* Multi Player Game:
Up to 3 pigs and one farmer player
*  Tag Mechanic (Win Condition):
In order to win, the piggy player must survive a certain amount of time.[f]
* In order for the farmer to win, he must kill all the pigs.
* WASD to move
* To select abilities: Click in HUD or press 1/2/3 for respective choice
* Mudballs (Pig Ability 1): Press key ‘1’ for mudball to appear in hand. Hold down (left click) projectile speed to increase. Release to throw a mud ball in the direction of the initial left click. The mudball path continues to go straight at a constant velocity until it hits an obstacle. If it hits the farmer, his velocity is temporarily reduced. 
* Camouflage:
The pig’s second ability of choice, activated by pressing “2” as a piggy player. This ability will turn the piggy invisible for a short while.
* Roll: [g]
The piggy’s movement ability. Activated by pressing “3”. Rolls him forwards with great velocity, and shorter cooldown. The roll also allows the piggy to crash through certain obstacles, making him immune to slowing effects from colliding into objects.
* Trap
The farmer’s “1” ability. The farmer starts with a supply of traps that he can place around the map. If a piggy runs into a trap, they are pinned in place for a short time.
* Swing rake:
The farmer’s “2” ability. The farmer swings his rake in a sweeping motion in the direction of the mouse. This ability can kill the pig.
* Grapple hook:
The farmer’s “3” ability. A grapple hook is fired from the farmer in the direction of the cursor. This hook can only hit walls or other immovable objects. The hook will quickly drag the farmer to the landing spot of the hook.
*  Main menu:
Allows players to adjust volume and host/join lobbies
* Lobby Screen:
Once in a lobby, the host should be able to select who the piggies and farmers are. Players should return to this screen between rounds/games
* During the game, all players have a HUD including their health and ability status 
* 2D physics engine for projectiles, players, obstacles.


Want-to-have Features:
[These are features that you would like to have by the project due date, but you’re unsure whether you’ll hit all of them. A good final project would have perhaps half of these completed. At least 5 are required. Again, fully describe each.]
* Grapple Hook: 
*  Multiple maps that each have different artistic styles[h]
*  Sound effects for different actions (taking damage, grapple hook, rolling)
*  Being able to select your starting abilities, or setting a loadout        
*  Power ups that give the player some sort of boost, such as speed, or refreshing your abilities
*  A piggy ability that creates a fake mirage/clone piggy that also runs away from the farmer.[i]
* Minimap in corner of HUD[j]
* Animated pixel art for abilities (grapple hook animation & sprite)


Stretch Features:
[These are features that we agree a fully complete version of this program would have, but that you probably will not have time to implement. A good final project does not necessarily need to have any of these completed at all. At least 3 are required. Again, fully describe each.]
*  Farmer or piggy AIs to allow players to always play in full lobbies
*  Skins you receive for winning a certain amount of games or something like that
*  Some sort of leveling system to unlock newer abilities.




Class List:
* Main
* MenuScreen        
* LobbyScreen
* ScreenSwitcher
* HUD
* Sprite - can determine collisions between other Actors
* Farmer - extends player
* Piggy - extends player
* Ability
* Power Up (if we have time)
* Loadout (if we have time)


* Map 
* Obstacle - is a actor
* DrawingSurface


Credits:
[Gives credit for project components. This includes both internal credit (your group members) and external credit (other people, websites, libraries). To do this:
* Tyler - 
* Sprite, player, obstacle


* Matthew - 
* Farmer, Piggy


* Larry -
MenuScreen
LobbyScreen


MapScreen


We are using processing




[a]I'd also recommend having an objective for the pigs instead of just having to hide. Ex. they could have things they need to collect, that way they aren't just afk in the corner and the farmer has no idea how to find them
[b]add more details about what each actor can do and the game constraints (how one wins etc)
[c]I need significantly more here to be able to envision your project. For example - is it top down or side view? How does the farmer "kill the pigs"?
[d]I think this needs to be discussed more throughout your ReadMe. In general, what does each of the farmer's weapons do? How do they interact with the map and the pig?
[e]I need significantly more here to be able to envision your project. For example - is it top down or side view? How does the farmer "kill the pigs"?
[f]you would probably need a timer class for this
[g]I don't understand how a roll would be different from just standard movement if you're playing from a birds eye perspective. What would be the benefit of the player doing a roll?
[h]Do you plan on having any map-specific features beyond cosmetic style? I think that would be really interesting. For example, having like a map with special physics would be interesting to see.
[i]this is a cool feature!
[j]I think the minimap would make sense in you features list, because it's part of the HUD that you've already included  and it's an important component of the game (assuming the map is larger than the window).