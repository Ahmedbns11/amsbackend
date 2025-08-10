package com.sip.ams.services;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sip.ams.entities.Article;
import com.sip.ams.dto.ArticleDTO;
import com.sip.ams.entities.Provider;
import com.sip.ams.repositories.ArticleRepository;
import com.sip.ams.repositories.ProviderRepository;
import org.springframework.web.multipart.MultipartFile;

import static com.sip.ams.services.ProviderServiceImp.getSaltString;

@Service
public class ArticleServiceImpl implements ArticleService{

	@Autowired
	ArticleRepository articleRepository;
	
	@Autowired
	ProviderRepository providerRepository;
	private final Path Root = Paths.get(System.getProperty("user.dir") + "/src/main/resources/static/uploads");

	@Override
	public List<Article> getAllArticles() {
		// TODO Auto-generated method stub
		return (List<Article>)this.articleRepository.findAll();
	}

	@Override
	public Article saveArticle(MultipartFile file, String libelle, double price, int providerId) {
		{
			// Generate new random image name
			String newImageName = getSaltString().concat(file.getOriginalFilename());

			try {
				Files.copy(file.getInputStream(), this.Root.resolve(newImageName)); // upload image
			} catch (Exception e) {
				throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
			}

			// Retrieve provider
			Provider provider = providerRepository.findById(providerId)
					.orElseThrow(() -> new RuntimeException("Provider not found with id: " + providerId));

			// Create Article with image name
			Article article = new Article(libelle, price, provider, newImageName);

			// Save Article
			return articleRepository.save(article);
		}
	}


	@Override
	public Optional<Article> getArticleById(int id) {
		// TODO Auto-generated method stub
		return this.articleRepository.findById(id);
	}

	@Override
	public void deleteArticleById(int id) {
		this.articleRepository.deleteById(id);
		
	}

	@Override
	public Article updateArticle(ArticleDTO articleModel) {
		int idArticle = articleModel.getId();
		Optional<Article> optArticle = this.getArticleById(idArticle);
		
		Optional<Provider> optProvider = this.providerRepository.findById(articleModel.getIdProvider());
		
		    Article article = optArticle.get();
		    Provider provider = optProvider.get();
		    
		    article.setLibelle(articleModel.getLibelle());
		    article.setPrice(articleModel.getPrice());
		    article.setProvider(provider);
			return article;
		}
	

}
