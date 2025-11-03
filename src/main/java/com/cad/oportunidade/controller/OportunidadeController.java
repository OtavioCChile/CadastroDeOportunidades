package com.cad.oportunidade.controller;


import com.cad.oportunidade.model.Oportunidade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import com.cad.oportunidade.service.OportunidadeService;
import com.cad.oportunidade.service.ResponsavelService;


@Controller
public class OportunidadeController {

    @Autowired
    private OportunidadeService service;

    @Autowired
    private ResponsavelService responsavelService;

    @GetMapping("/")
    public ModelAndView findAll() {
        ModelAndView mv = new ModelAndView("/oportunidade");
        mv.addObject("oportunidade", service.findAll());

        return mv;
    }


    @GetMapping("/add")
    public ModelAndView add(Oportunidade oportunidade) {

        ModelAndView mv = new ModelAndView("/oportunidadeAdd");
        mv.addObject("oportunidade", oportunidade);
        mv.addObject("responsavel", responsavelService.findAll());
        return mv;
    }


    @GetMapping("/edit/{id}")
    public ModelAndView edit(@PathVariable("id") Long id) {

        return add(service.findOne(id).get());
    }

    @GetMapping("/delete/{id}")
    public ModelAndView delete(@PathVariable("id") Long id) {
        service.delete(id);
        return findAll();
    }

    @PostMapping("/save")
    public ModelAndView save(Oportunidade oportunidade, BindingResult result) {
        if (result.hasErrors()) {
            return add(oportunidade);
        }
        service.save(oportunidade);
        return findAll();
    }

}
