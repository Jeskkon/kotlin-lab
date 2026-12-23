package main.patterns.creational

interface ChessPiece{
    val file: Char
    val rank: Char
}

data class King(
    override val file: Char,
    override val rank: Char,
) : ChessPiece

data class Queen(
    override val file: Char,
    override val rank: Char,
): ChessPiece

data class Rook(
    override val file: Char,
    override val rank: Char,
): ChessPiece

data class Bishop(
    override val file: Char,
    override val rank: Char,
): ChessPiece

data class Knight(
    override val file: Char,
    override val rank: Char,
): ChessPiece

data class Pawn(
    override val file: Char,
    override val rank: Char,
): ChessPiece

fun createPiece(notation: String): ChessPiece{
    val (type, file, rank) = notation.toCharArray()

    when (type){
        'k' -> return King(file, rank)
        'q' -> return Queen(file, rank)
        'r' -> return Rook(file, rank)
        'b' -> return Bishop(file, rank)
        'h' -> return Knight(file, rank)
        'p' -> return Pawn(file, rank)
        else -> throw IllegalArgumentException("Unknown chess type $type")
    }
}


fun main(){
    val notation = "k13"
    val piece = createPiece(notation)
    println(piece)
}