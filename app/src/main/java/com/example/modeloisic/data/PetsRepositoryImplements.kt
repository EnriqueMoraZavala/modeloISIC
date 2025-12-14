package com.example.modeloisic.data

class PetsRepositoryImplements: PetsRepository {
    override fun getPets(): List<Pet> {
        return listOf(
            Pet(1, "Buddy", "Dog"),
            Pet(2, "Lucy", "Cat"),
            Pet(3, "Charlie", "Dog"),
            Pet(4, "Bella", "Dog"),
            Pet(5, "Lola", "Cat"),
            Pet(6, "Max", "Dog"),
            Pet(7, "Daisy", "Dog"),
            Pet(8, "Rocky", "Dog"),
            Pet(9, "Sadie", "Cat"),
            Pet(10, "Milo", "Dog"),
            Pet(11, "Mac", "Dog")
        )
    }
}