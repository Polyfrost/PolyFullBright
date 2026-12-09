plugins {
    id("dev.kikugie.stonecutter")
}

stonecutter active "26.4" /* [SC] DO NOT EDIT */

stonecutter {
    tasks {
        order("publishModrinth")
        order("publishCurseforge")
    }
}
