package com.example.demo.controller; // Refrescando el compilador

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Pokemon;
import com.example.demo.service.PokemonService;

@Controller
public class PokemonController {

    @Autowired
    private PokemonService service;

    @GetMapping({ "/pokemon" })
    public String mostrarPokemon(Model model) {
        List<Pokemon> pokemons = new ArrayList<>();
        Random r = new Random();
        // Usamos un Set para asegurarnos de que no se repitan los IDs
        Set<Integer> idsUsados = new HashSet<>();

        // Bucle para obtener exactamente 10 Pokémon
        while (pokemons.size() < 10) {
            // Rango de Gen 1 y 2 (IDs del 1 al 251)
            int id = r.nextInt(251) + 1;

            // Solo lo añadimos si no ha salido ya
            if (!idsUsados.contains(id)) {
                Pokemon pokemon = service.obtenerPokemon(id);

                if (pokemon != null) {
                    // Seteamos la imagen usando el ID aleatorio
                    pokemon.setImagen(
                            "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/"
                                    + id + ".png");

                    pokemons.add(pokemon);
                    idsUsados.add(id);
                }
            }
        }

        model.addAttribute("pokemons", pokemons);
        return "pokemon"; // Nombre de tu archivo pokemon.html
    }

    @GetMapping({ "/pokemon/{id}" })
    public String mostrarPokemon(@PathVariable(required = true) Integer id, Model model) {
        Pokemon pokemon = service.obtenerPokemon(id);
        if (pokemon == null) {
            model.addAttribute("error", "No se pudo obtener el Pokémon");
            return "error"; // plantilla Thymeleaf error.html
        }
        pokemon.setImagen(
                "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/" + id
                        + ".png");
        model.addAttribute("pokemon", pokemon);
        return "pokemonDetalle"; // plantilla pokemonDetalle.html
    }

    @GetMapping("/generacion3")
    public String irGeneracionTres() {
        return "error"; // Busca el archivo error.html donde tienes al Charizard
    }
}