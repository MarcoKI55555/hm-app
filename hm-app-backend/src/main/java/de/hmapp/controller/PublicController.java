package de.hmapp.controller;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import de.hmapp.repo.PublicLinkRepo;
import de.hmapp.repo.OperationRepo;
import de.hmapp.model.PublicLink;
import de.hmapp.model.Operation;
import java.time.OffsetDateTime;
import java.util.Map;

@RestController @RequestMapping("/api/public") @RequiredArgsConstructor
public class PublicController {
  private final PublicLinkRepo plRepo;
  private final OperationRepo opRepo;

  @PostMapping("/submit-report")
  public Object submit(@RequestBody Map<String,Object> body){
    String token=(String)body.get("token"); var opl = plRepo.findByToken(token);
    if(opl.isEmpty()) return Map.of("ok",false,"msg","link not found");
    Long liegId = opl.get().getLiegenschaftId();
    Operation o = new Operation(); o.setLiegenschaftId(liegId); o.setTitel((String)body.get("title")); o.setOrt((String)body.get("ort")); o.setBeschreibung((String)body.get("description")); o.setStatus("neu"); o.setCreatedAt(OffsetDateTime.now()); opRepo.save(o);
    return Map.of("ok",true);
  }
}
