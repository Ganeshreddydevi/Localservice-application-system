package localservice.pack;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LocalServiceController {

@Autowired
LocalServiceDao dao;

@RequestMapping("/")
public String home(Model model){

List<LocalService> list=dao.getAllServices();

model.addAttribute("services",list);

return "index";
}

@RequestMapping("/addService")
public String addForm(){

return "addService";
}

@PostMapping("/saveService")
public String save(LocalService s){

dao.saveService(s);

return "redirect:/";
}

@RequestMapping("/delete/{id}")
public String delete(@PathVariable int id){

dao.deleteService(id);

return "redirect:/";
}

@RequestMapping("/edit/{id}")
public String edit(@PathVariable int id,Model model){

LocalService s=dao.getServiceById(id);

model.addAttribute("service",s);

return "editService";
}

@RequestMapping("/updateService")
public String update(LocalService s){

dao.updateService(s);

return "redirect:/";
}

@GetMapping("/search")
public String search(@RequestParam("keyword") String keyword, Model model){

List<LocalService> list = dao.searchService(keyword,keyword);

model.addAttribute("services", list);

return "index";
}

}