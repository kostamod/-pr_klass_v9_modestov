import javax.swing.text.StyledEditorKit

class Univers
    (var name: String = " ",
               var student: Int = 0,
               var isPublic: Boolean = false)
{


        fun Printinfo() {
            println("Название : $name")
            println("Кол-во студентов : $student")
            println("Гос.университет?: ${if (isPublic) "да" else "нет"}")
        }
    fun Studentmnog(): Boolean {
        return student >10000
    }
    fun IsPrivate(): Boolean{
        return !isPublic
    }




}
