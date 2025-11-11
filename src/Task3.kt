fun canCast(spell: Spell): Boolean {
    val nameLength = spell.name.length <= level * 2
    val size = spell.width <= 5 && spell.height <= 5
    return nameLength && size
}