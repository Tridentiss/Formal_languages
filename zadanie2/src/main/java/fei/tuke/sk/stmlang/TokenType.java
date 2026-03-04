package fei.tuke.sk.stmlang;

public enum TokenType {
    // keywords
    COMMANDS, EVENTS, RESET_COMMANDS, STATE, ACTIONS,
    // others
    EOF,//, I_LOVE_FORMAL_LANGUAGES
    IDENTIFIER,    // Pre identifikátory, ktoré nie sú kľúčovými slovami ani špeciálnymi znakmi
    CHAR_LITERAL,  // Pre znakové literály, napr. 'a', 'U', 'C'
    OPEN_BRACE,    // Začiatočná zátvorka '{'
    CLOSE_BRACE,   // Koncová zátvorka '}'
    SQARE_OPEN_BRACE, // Zaciatocná hranata zátvorka '['
    SQUARE_CLOSE_BRACE, // Koncová hranata zátvorka ']'
    EQUALS,        // Znak '='
    ARROW          // Šípka '-->'
}