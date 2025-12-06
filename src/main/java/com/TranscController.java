package com;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TranscController {
	@Autowired
	RecieverRepo rr;
	@Autowired
	SenderRepo sr;

	@PostMapping("/getval")
	public String PostData(@RequestBody Transaction t) {
		sr.save(t.getSe());
		rr.save(t.getRe());
		return "saved";
	}

	@GetMapping("/getvals")
	public String getData(@RequestBody Transaction t) {
		sr.save(t.getSe());
		int a = 10 / 0;
		rr.save(t.getRe());
		return "saved";

	}

	@GetMapping("/getvalss")
	@Transactional
	public String getDatas(@RequestBody Transaction t) {
		sr.save(t.getSe());
		int a = 10 / 0;
		rr.save(t.getRe());
		return "saved";

	}

}
