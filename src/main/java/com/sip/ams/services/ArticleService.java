package com.sip.ams.services;

import java.util.List;
import java.util.Optional;

import com.sip.ams.entities.Article;

public interface ArticleService {  // CRUD
	public List<Article> getAllArticles(); // select R(Read)
	public Article saveArticle(Article article); // insert ou bien update C(Create|Update)
	public Optional<Article> getArticleById(int id);  //Select
	public void deleteArticleById(int id);  // Delete

}
