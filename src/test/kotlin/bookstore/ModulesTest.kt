package bookstore

import org.springframework.modulith.core.ApplicationModules
import org.springframework.modulith.docs.Documenter
import kotlin.test.Test

class ModulesTest {

    @Test
    fun testModules() {
        val am = ApplicationModules.of(App::class.java)
        Documenter(am)
            .writeDocumentation()
            .writeIndividualModulesAsPlantUml()
        am.verify()

        println(am)

    }

}
