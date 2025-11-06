package com.senac.doacao.clientFeing;

import com.senac.doacao.dto.DoadorDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "doadorClient", url = "http://10.136.64.202:8080", path = "/doador")
public interface DoadorFeignClient {

    @PostMapping("/cadastrardoador")
    DoadorDto cadastrarDoador(@RequestBody DoadorDto doadorDto);
}
