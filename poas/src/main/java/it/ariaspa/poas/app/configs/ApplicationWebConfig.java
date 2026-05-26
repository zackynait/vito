package it.ariaspa.poas.app.configs;

import java.nio.charset.StandardCharsets;
import java.util.Properties;

import javax.sql.DataSource;

import org.dozer.DozerBeanMapper;
import org.dozer.Mapper;
import org.dozer.loader.api.BeanMappingBuilder;
import org.dozer.loader.api.FieldsMappingOptions;
import org.hibernate.cfg.AvailableSettings;
import org.hibernate.hql.spi.id.local.LocalTemporaryTableBulkIdStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;
import org.springframework.core.env.Environment;
import org.springframework.jndi.JndiTemplate;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.validation.Validator;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.tiles3.TilesConfigurer;
import org.springframework.web.servlet.view.tiles3.TilesViewResolver;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.hibernate5.Hibernate5Module;

import it.ariaspa.poas.app.components.interceptors.BaseInterceptor;
import it.ariaspa.poas.app.components.interceptors.PagerInterceptor;
import it.ariaspa.poas.app.components.interceptors.RiepilogoPianoOrganizzativoInterceptor;
import it.ariaspa.poas.app.components.interceptors.RiepilogoRilevazioneInterceptor;
import it.ariaspa.poas.app.generals.constants.PropertyConstants;
import it.ariaspa.poas.app.generals.constants.SpringConstants;
import it.ariaspa.poas.app.generals.converters.DateConverter;
import it.ariaspa.poas.model.entities.CoperturaDipartimentoView;
import it.ariaspa.poas.model.entities.CoperturaUnitaOrganizzativaView;
import it.ariaspa.poas.model.entities.DipartimentoFunzionale;
import it.ariaspa.poas.model.entities.DipartimentoGestionale;
import it.ariaspa.poas.model.entities.Documento;
import it.ariaspa.poas.model.entities.Funzione;
import it.ariaspa.poas.model.entities.Rilevazione;
import it.ariaspa.poas.model.entities.RilevazionePianoOrganizzativo;
import it.ariaspa.poas.model.entities.UnitaOrganizzativa;
import it.ariaspa.poas.model.entities.UnitaOrganizzativaView;
import it.ariaspa.poas.model.generals.fields.CoperturaDipartimentoViewField;
import it.ariaspa.poas.model.generals.fields.CoperturaUnitaOrganizzativaViewField;
import it.ariaspa.poas.model.generals.fields.DipartimentoFunzionaleField;
import it.ariaspa.poas.model.generals.fields.DipartimentoGestionaleField;
import it.ariaspa.poas.model.generals.fields.DocumentoField;
import it.ariaspa.poas.model.generals.fields.FunzioneField;
import it.ariaspa.poas.model.generals.fields.RilevazioneField;
import it.ariaspa.poas.model.generals.fields.RilevazionePianoOrganizzativoField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaField;
import it.ariaspa.poas.model.generals.fields.UnitaOrganizzativaViewField;
import it.ariaspa.poas.spring.dto.CoperturaDipartimentoViewDto;
import it.ariaspa.poas.spring.dto.CoperturaUnitaOrganizzativaViewDto;
import it.ariaspa.poas.spring.dto.DipartimentoFunzionaleDto;
import it.ariaspa.poas.spring.dto.DipartimentoGestionaleDto;
import it.ariaspa.poas.spring.dto.DocumentoDto;
import it.ariaspa.poas.spring.dto.FunzioneDto;
import it.ariaspa.poas.spring.dto.RilevazioneDto;
import it.ariaspa.poas.spring.dto.RilevazionePianoOrganizzativoDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaDto;
import it.ariaspa.poas.spring.dto.UnitaOrganizzativaViewDto;

@Configuration
@EnableAsync
@EnableWebMvc
@EnableTransactionManagement
@EnableAspectJAutoProxy(proxyTargetClass=true)
@PropertySources({
	@PropertySource(SpringConstants.PROPERTY_SOURCE_CONNECTION),
	@PropertySource(SpringConstants.PROPERTY_SOURCE_APPLICATION),
	@PropertySource(SpringConstants.PROPERTY_SOURCE_BUNDLE)
})
@ComponentScan(SpringConstants.SCAN_APPLICATION)
public class ApplicationWebConfig implements WebMvcConfigurer {
	@Autowired
	private Environment environment;
	@Autowired
	private BaseInterceptor baseInterceptor;
	@Autowired
	private PagerInterceptor pagingInterceptor;
	@Autowired
	private RiepilogoPianoOrganizzativoInterceptor riepilogoPianoOrganizzativoInterceptor;
	@Autowired
	private RiepilogoRilevazioneInterceptor riepilogoRilevazioneInterceptor;

	@Override
	public void addViewControllers(ViewControllerRegistry registry) {
		registry
			.addViewController(SpringConstants.RESOURCE_LOCATION_ROOT)
			.setViewName(SpringConstants.MODEL_VIEW_REDIRECT_AVVISI);
	}
	
	@Override
	public void configureViewResolvers(ViewResolverRegistry registry) {
		TilesViewResolver viewResolver = new TilesViewResolver();
		registry.viewResolver(viewResolver);
	}
	
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry
        	.addResourceHandler(SpringConstants.PATTERN_STATIC)
        	.addResourceLocations(SpringConstants.RESOURCE_LOCATION_STATIC);
        registry
        	.addResourceHandler(SpringConstants.PATTERN_KEEPALIVE)
        	.addResourceLocations(SpringConstants.RESOURCE_LOCATION_ROOT);
    }
    
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
		registry
			.addInterceptor(baseInterceptor)
			.excludePathPatterns(SpringConstants.PATTERN_INTERCEPTOR_BASE_EXCLUDE);
		registry
			.addInterceptor(pagingInterceptor)
			.addPathPatterns(SpringConstants.PATTERN_INTERCEPTOR_PAGING_INCLUDE);
		registry
			.addInterceptor(riepilogoPianoOrganizzativoInterceptor)
			.addPathPatterns(SpringConstants.PATTERN_INTERCEPTOR_RIEPILOGO_PIANO_ORGANIZZATIVO_INCLUDE);
		registry
			.addInterceptor(riepilogoRilevazioneInterceptor)
			.addPathPatterns(SpringConstants.PATTERN_INTERCEPTOR_RIEPILOGO_RILEVAZIONE_INCLUDE);
	}
	
	@Bean
	public CommonsMultipartResolver multipartResolver() {
		CommonsMultipartResolver commonsMultipartResolver = new CommonsMultipartResolver();
		commonsMultipartResolver.setMaxUploadSize(47185920);
		
		return commonsMultipartResolver;
	}
	
    @Bean
    public TilesConfigurer tilesConfigurer() {
        TilesConfigurer tilesConfigurer = new TilesConfigurer();
        tilesConfigurer.setDefinitions(new String[] {SpringConstants.PATH_TILES});
        tilesConfigurer.setCheckRefresh(true);
        
        return tilesConfigurer;
    }
	
	@Bean
	public DataSource dataSource() throws Exception {
		return ((DataSource) new JndiTemplate().lookup(environment.getProperty(PropertyConstants.PROPERTY_ORACLE_JDBC_JNDI_URL)));
	}
	
	@Bean(value=SpringConstants.BEAN_ORACLE_SESSION_FACTORY)
	public LocalSessionFactoryBean localSessionFactoryBean() throws Exception {
		Properties properties = new Properties();
		properties.put(AvailableSettings.DIALECT, ApplicationDialect.class.getName());
		properties.put(AvailableSettings.SHOW_SQL, Boolean.FALSE);
		properties.put(AvailableSettings.HQL_BULK_ID_STRATEGY, LocalTemporaryTableBulkIdStrategy.class.getName());
		
		LocalSessionFactoryBean localSessionFactoryBean = new LocalSessionFactoryBean();
		localSessionFactoryBean.setDataSource(dataSource());
		localSessionFactoryBean.setPackagesToScan(SpringConstants.SCAN_APPLICATION);
		localSessionFactoryBean.setHibernateProperties(properties);

		return localSessionFactoryBean;
	}

	@Bean(value=SpringConstants.BEAN_ORACLE_TRANSACTION_MANAGER)
	public HibernateTransactionManager hibernateTransactionManager() throws Exception {
		HibernateTransactionManager hibernateTransactionManager = new HibernateTransactionManager();
		hibernateTransactionManager.setSessionFactory(localSessionFactoryBean().getObject());
		
		return hibernateTransactionManager;
	}
	
	@Bean
	public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
		return new PropertySourcesPlaceholderConfigurer();
	}
	
	@Bean
	public MessageSource messageSource() {
		ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
		messageSource.setBasenames("classpath:bundle");
		messageSource.setDefaultEncoding(StandardCharsets.ISO_8859_1.name());
		
		return messageSource;
	}
	
	@Bean
	public LocalValidatorFactoryBean validator() {
		LocalValidatorFactoryBean localValidatorFactoryBean = new LocalValidatorFactoryBean();
		localValidatorFactoryBean.setValidationMessageSource(messageSource());
		
		return localValidatorFactoryBean;
	}
	
	@Override
	public Validator getValidator() {
	    return validator();
	}
	
	@Bean(value=SpringConstants.BEAN_DOCUMENT_TASK_EXECUTOR)
	public ThreadPoolTaskExecutor documentTaskExecutor() {
		ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
		threadPoolTaskExecutor.setCorePoolSize(20);
		threadPoolTaskExecutor.setMaxPoolSize(30);
		threadPoolTaskExecutor.setQueueCapacity(100);
		threadPoolTaskExecutor.setThreadNamePrefix("POAS-DocumentAsyncThread-");
		threadPoolTaskExecutor.initialize();
		
		return threadPoolTaskExecutor;
	}
	
	@Bean(value=SpringConstants.BEAN_EMAIL_TASK_EXECUTOR)
	public ThreadPoolTaskExecutor emailTaskExecutor() {
		ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
		threadPoolTaskExecutor.setCorePoolSize(2);
		threadPoolTaskExecutor.setMaxPoolSize(5);
		threadPoolTaskExecutor.setQueueCapacity(10);
		threadPoolTaskExecutor.setThreadNamePrefix("POAS-MailAsyncThread-");
		threadPoolTaskExecutor.initialize();
		
		return threadPoolTaskExecutor;
	}
	
	@Bean
	public JavaMailSender getJavaMailSender() {
	    JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
	    mailSender.setHost(environment.getProperty(PropertyConstants.PROPERTY_MAIL_HOST));
	    mailSender.setPort(Integer.parseInt(environment.getProperty(PropertyConstants.PROPERTY_MAIL_PORT)));
	    mailSender.setUsername(environment.getProperty(PropertyConstants.PROPERTY_MAIL_USERNAME));
	    mailSender.setPassword(environment.getProperty(PropertyConstants.PROPERTY_MAIL_PASSWORD));
	    mailSender.setProtocol(environment.getProperty(PropertyConstants.PROPERTY_MAIL_PROTOCOL));
	    
	    Properties properties = mailSender.getJavaMailProperties();
	    properties.put("mail.smtp.auth", environment.getProperty(PropertyConstants.PROPERTY_MAIL_AUTH));
	    properties.put("mail.debug", environment.getProperty(PropertyConstants.PROPERTY_MAIL_DEBUG));
	    
	    return mailSender;
	}
	
	@Bean
	public ObjectMapper objectMapper() {
		ObjectMapper objectMapper = new ObjectMapper();
		objectMapper.registerModule(new Hibernate5Module());
		
		return objectMapper;
	}
	
	@Bean
	public Mapper mapper() {
		DozerBeanMapper mapper = new DozerBeanMapper();
		mapper.addMapping(new BeanMappingBuilder() {
			@Override
			protected void configure() {
				mapping(DipartimentoGestionale.class, DipartimentoGestionaleDto.class)
					.fields(DipartimentoGestionaleField.FIELD_DATA_ATTUAZIONE, DipartimentoGestionaleField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(DipartimentoGestionaleField.FIELD_DATA_TERMINE, DipartimentoGestionaleField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(UnitaOrganizzativa.class, UnitaOrganizzativaDto.class)
					.fields(UnitaOrganizzativaField.FIELD_DATA_ATTUAZIONE, UnitaOrganizzativaField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(UnitaOrganizzativaField.FIELD_DATA_TERMINE, UnitaOrganizzativaField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(UnitaOrganizzativaView.class, UnitaOrganizzativaViewDto.class)
					.fields(UnitaOrganizzativaViewField.FIELD_DATA_ATTUAZIONE, UnitaOrganizzativaViewField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(UnitaOrganizzativaViewField.FIELD_DATA_TERMINE, UnitaOrganizzativaViewField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(Funzione.class, FunzioneDto.class)
					.fields(FunzioneField.FIELD_DATA_ATTUAZIONE, FunzioneField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(FunzioneField.FIELD_DATA_TERMINE, FunzioneField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(DipartimentoFunzionale.class, DipartimentoFunzionaleDto.class)
					.fields(DipartimentoFunzionaleField.FIELD_DATA_ATTUAZIONE, DipartimentoFunzionaleField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(DipartimentoFunzionaleField.FIELD_DATA_TERMINE, DipartimentoFunzionaleField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(Documento.class, DocumentoDto.class)
					.fields(DocumentoField.FIELD_DATA_INIZIO_VALIDITA, DocumentoField.FIELD_DATA_INIZIO_VALIDITA, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(DocumentoField.FIELD_DATA_FINE_VALIDITA, DocumentoField.FIELD_DATA_FINE_VALIDITA, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(Rilevazione.class, RilevazioneDto.class)
					.fields(RilevazioneField.FIELD_DATA_RILEVAZIONE, RilevazioneField.FIELD_DATA_RILEVAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(RilevazioneField.FIELD_DATA_SCADENZA, RilevazioneField.FIELD_DATA_SCADENZA, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(RilevazionePianoOrganizzativo.class, RilevazionePianoOrganizzativoDto.class)
					.fields(RilevazionePianoOrganizzativoField.FIELD_DATA_SCADENZA, RilevazionePianoOrganizzativoField.FIELD_DATA_SCADENZA, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(CoperturaDipartimentoView.class, CoperturaDipartimentoViewDto.class)
					.fields(CoperturaDipartimentoViewField.FIELD_DATA_ATTUAZIONE, CoperturaDipartimentoViewField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(CoperturaDipartimentoViewField.FIELD_DATA_TERMINE, CoperturaDipartimentoViewField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
				
				mapping(CoperturaUnitaOrganizzativaView.class, CoperturaUnitaOrganizzativaViewDto.class)
					.fields(CoperturaUnitaOrganizzativaViewField.FIELD_DATA_ATTUAZIONE, CoperturaUnitaOrganizzativaViewField.FIELD_DATA_ATTUAZIONE, FieldsMappingOptions.customConverter(DateConverter.class))
					.fields(CoperturaUnitaOrganizzativaViewField.FIELD_DATA_TERMINE, CoperturaUnitaOrganizzativaViewField.FIELD_DATA_TERMINE, FieldsMappingOptions.customConverter(DateConverter.class));
			}
        });
		
		return mapper;
	}
}