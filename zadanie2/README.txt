
StateMachineDefinition → { Entity }
Entity                 → ( Commands | Events | ResetCommands | State )
Commands               → "commands" "{" { Command } "}"
Events                 → "events" "{" { Event } "}"
ResetCommands          → "resetCommands" "{" { Identifier } "}"
State                  → "state" Identifier "{"  [Actions] { Transitions } "}"
Actions                → "actions" "[" { Identifier } "]"
Transitions            → Identifier "-->" Identifier
Command                → Identifier CharLiteral
Event                  → Identifier "=" CharLiteral
Identifier             → ( Letter) { Letter | Digit }
CharLiteral            → "'" Character "'"
Letter                 → "a" | "b" | ... | "z" | "A" | "B" | ... | "Z"
Digit                  → "0" | "1" | ... | "9"
Character              → any character
