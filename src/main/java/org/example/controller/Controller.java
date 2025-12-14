package org.example.controller;

import java.util.List;

import org.example.entity.Category;
import org.example.entity.Product;
import org.example.entity.User;
import org.example.repository.CategoryRepository;
import org.example.repository.ProductRepository;
import org.example.repository.UserRepository;
import org.example.vo.AddCategoryRequest;
import org.example.vo.ListResult;
import org.example.vo.LoginRequest;
import org.example.vo.ResponseVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Controller {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private CategoryRepository categoryRepository;

  @Autowired
  private ProductRepository productRepository;

  @PostMapping("/user/save")
  public User createUser(@RequestBody User user ){
    return userRepository.save( user );
  }

  @PostMapping("/login")
  public ResponseVO login(@RequestBody LoginRequest request) {
    if ( request == null || !StringUtils.hasText( request.getUsername() ) || !StringUtils.hasText( request.getPassword() ) ) {
      return ResponseVO.getResponseVO( ResponseVO.FAIL_CODE, "请输入用户名密码", null );
    }

    User user = userRepository.findUserByUsername( request.getUsername() );
    if ( user != null && user.getPassword().equals( request.getPassword() ) ) {
      return ResponseVO.getResponseVO( ResponseVO.SUCCESS_CODE, "登录成功", user );
    } else {
      return ResponseVO.getResponseVO( ResponseVO.FAIL_CODE, "用户名密码不正确", null );
    }
  }

  @PostMapping("/manage/category/add")
  public ResponseVO addCategory(@RequestBody AddCategoryRequest addCategoryRequest ){
    if ( !StringUtils.hasText( addCategoryRequest.getCategoryName() ) ) {
      return ResponseVO.getResponseVO( ResponseVO.FAIL_CODE, "分类名称不能为空", null );
    }
    Category category = new Category();
    category.setName( addCategoryRequest.getCategoryName() );
    category.setParentId( StringUtils.hasText( addCategoryRequest.getParentId() ) ? addCategoryRequest.getParentId() : "0" );
    Category result = categoryRepository.save( category );
    return ResponseVO.getResponseVO( ResponseVO.SUCCESS_CODE, "创建成功", result );
  }

  @GetMapping("/manage/category/list")
  public ResponseVO getCategory(@RequestParam String parentId ){
    List<Category> category = categoryRepository.findCategoryByParentId( parentId );
    return ResponseVO.getResponseVO( ResponseVO.SUCCESS_CODE, "获取分类类别成功", category );
  }

  @GetMapping("/manage/product/list")
  public ResponseVO getProducts(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "5") int pageSize){
    if ( pageNum < 0 ) {
      pageNum = 0;
    }
    Page<Product> all = productRepository.findAll( PageRequest.of( pageNum - 1, pageSize ) );
    ListResult<Product> listResult = new ListResult<>();
    listResult.setTotal( all.getNumberOfElements() );
    listResult.setList( all.getContent() );
    return ResponseVO.getResponseVO( ResponseVO.SUCCESS_CODE, "获取产品列表成功", listResult );
  }

  @GetMapping("/manage/product/search")
  public ResponseVO searchProducts(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "5") int pageSize, @RequestParam String searchName, @RequestParam String searchType){
    if ( !StringUtils.hasText( searchName ) || !StringUtils.hasText( searchType ) ) {
      return ResponseVO.getResponseVO( ResponseVO.FAIL_CODE, "请求参数错误", null );
    }
    Page<Product> results;
    if ( "productName".equals( searchType ) ) {
      results = productRepository.findByNameContainingIgnoreCase( searchName, PageRequest.of( pageNum - 1, pageSize ) );
    } else {
      results = productRepository.findByDescContainingIgnoreCase( searchName, PageRequest.of( pageNum - 1, pageSize ) );
    }
    ListResult<Product> listResult = new ListResult<>();
    listResult.setTotal( results.getNumberOfElements() );
    listResult.setList( results.getContent() );
    return ResponseVO.getResponseVO( ResponseVO.SUCCESS_CODE, "获取产品列表成功", listResult );
  }

  @PostMapping("/manage/product/add")
  public ResponseVO addProduct(@RequestBody Product product){
    Product save = productRepository.save( product );
    return ResponseVO.getResponseVO( ResponseVO.SUCCESS_CODE, "保存产品成功", save );
  }

}
