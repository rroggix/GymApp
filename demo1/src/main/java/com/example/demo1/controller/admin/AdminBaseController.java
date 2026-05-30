package com.example.demo1.controller.admin;

import com.example.demo1.viewModel.BaseViewModel;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping()
public interface AdminBaseController {

    BaseViewModel createBaseViewModel(String title);
}
