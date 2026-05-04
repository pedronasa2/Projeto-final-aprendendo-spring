package loja.informatica.Controllers;

import jakarta.transaction.Transactional;
import loja.informatica.NotaFiscal.NotaFiscalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriBuilder;
import org.springframework.web.util.UriComponentsBuilder;

@Controller
@RequestMapping("/notafiscal")
public class NotaFiscalController {

    @Autowired
    private NotaFiscalService service;


    @PostMapping("/{idCliente}")
    @Transactional
    public ResponseEntity criarNota(@PathVariable Long idCliente, UriComponentsBuilder uriBuilder){
        try{
            var nota =service.criarNota(idCliente);
            var uri = uriBuilder.path("/notafiscal/{id}").buildAndExpand(nota.id()).toUri();
            return ResponseEntity.created(uri).body(uri);

        }catch (Exception e ){
            return ResponseEntity.badRequest().body(e);
        }
    }

    @GetMapping
    public ResponseEntity listarTodas(){


            return ResponseEntity.ok(service.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity listarUnico(@PathVariable Long id){
        try{
            return ResponseEntity.ok(service.listaItem(id));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e);
        }
    }

    @PostMapping("/{idNota}/adcionar/{idProduto}")
    public ResponseEntity adcionarItem(@PathVariable Long idNota, @PathVariable Long idProduto){
        try{
            return ResponseEntity.ok(service.adicionarProduto(idNota, idProduto));
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e);
        }
    }



}
