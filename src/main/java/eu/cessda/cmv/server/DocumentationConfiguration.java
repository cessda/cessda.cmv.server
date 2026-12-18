/*-
 * #%L
 * CESSDA Metadata Validator
 * %%
 * Copyright (C) 2020 - 2026 CESSDA ERIC
 * %%
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * #L%
 */
package eu.cessda.cmv.server;

import eu.cessda.cmv.server.api.ResourceNotFoundException;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.web.servlet.HandlerExceptionResolver;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.handler.AbstractHandlerMethodExceptionResolver;
import org.springframework.web.servlet.mvc.method.annotation.ExceptionHandlerExceptionResolver;
import org.springframework.web.servlet.resource.PathResourceResolver;
import org.springframework.web.servlet.resource.ResourceHttpRequestHandler;
import org.springframework.web.servlet.resource.ResourceResolverChain;

import javax.annotation.ParametersAreNonnullByDefault;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * Configures the web application to serve the documentation and metadata profiles.
 */
@Configuration
public class DocumentationConfiguration implements WebMvcConfigurer
{
	// Latest profile constants
	public static final String CDC_DDI_25_LATEST = "3.2.0";
	public static final String CDC_DDI_122_LATEST = "3.1.0";
	public static final String CDC_DDI_33_LATEST = "3.0.0";
	public static final String CDC_DDI_32_LATEST = "3.0.0";
	public static final String CDC_DDI_26_LATEST = "3.0.0";
	public static final String EQB_DDI_25_LATEST = "2.0.0";
	public static final String EQB_DDI_32_LATEST = "0.2.0";

	@Override
	public void addResourceHandlers( ResourceHandlerRegistry registry )
	{
		PathResourceResolver pathResourceResolver = new PathResourceResolver()
		{
			// https://github.com/spring-projects/spring-framework/issues/22619#issue-423373838
			@Override
			public Resource resolveResource(
					HttpServletRequest request,
					@NonNull String requestPath,
					@NonNull List<? extends Resource> locations,
					@NonNull ResourceResolverChain chain )
			{
				Resource resource = super.resolveResource( request, requestPath, locations, chain );
				if ( resource == null )
				{
					if (request != null)
					{
						throw new ResourceNotFoundException(request.getMethod(), requestPath);
					}
					else
					{
						throw new ResourceNotFoundException(requestPath);
					}
				}
				return resource;
			}
		};
		// Documentation handler.
		registry.addResourceHandler( "/documentation/**" )
				.addResourceLocations( "classpath:/cmv-documentation/" )
				.resourceChain( false )
				.addResolver( pathResourceResolver );

		// Static content resource handler.
		registry.addResourceHandler( "/**" )
				.addResourceLocations( "classpath:/static/" )
				.resourceChain( false )
				.addResolver( pathResourceResolver );
	}

	/**
	 * Setup redirects for the documentation and the latest version of the DDI profiles.
	 */
	@Override
	public void addViewControllers( ViewControllerRegistry registry )
	{
		// Documentation redirects
		registry.addRedirectViewController( "/documentation", "/documentation/index.html" );
		registry.addRedirectViewController( "/documentation/", "/documentation" );

		// CDC profile redirects
		registry.addRedirectViewController( "/profiles/cdc/ddi-1.2.2/latest/profile.xml", "/profiles/cdc/ddi-1.2.2/" + CDC_DDI_122_LATEST + "/profile.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-1.2.2/latest/profile.html", "/profiles/cdc/ddi-1.2.2/" + CDC_DDI_122_LATEST + "/profile.html");
		registry.addRedirectViewController( "/profiles/cdc/ddi-1.2.2/latest/profile-mono.xml", "/profiles/cdc/ddi-1.2.2/" + CDC_DDI_122_LATEST + "/profile-mono.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-1.2.2/latest/profile-mono.html", "/profiles/cdc/ddi-1.2.2/" + CDC_DDI_122_LATEST + "/profile-mono.html");

		registry.addRedirectViewController( "/profiles/cdc/ddi-2.5/latest/profile.xml", "/profiles/cdc/ddi-2.5/" + CDC_DDI_25_LATEST + "/profile.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-2.5/latest/profile.html", "/profiles/cdc/ddi-2.5/" + CDC_DDI_25_LATEST + "/profile.html");
		registry.addRedirectViewController( "/profiles/cdc/ddi-2.5/latest/profile-mono.xml", "/profiles/cdc/ddi-2.5/" + CDC_DDI_25_LATEST + "/profile-mono.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-2.5/latest/profile-mono.html", "/profiles/cdc/ddi-2.5/" + CDC_DDI_25_LATEST + "/profile-mono.html");

		registry.addRedirectViewController( "/profiles/cdc/ddi-2.6/latest/profile-mono.xml", "/profiles/cdc/ddi-2.6/" + CDC_DDI_26_LATEST + "/profile-mono.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-2.6/latest/profile-mono.html", "/profiles/cdc/ddi-2.6/" + CDC_DDI_26_LATEST + "/profile-mono.html");

		registry.addRedirectViewController( "/profiles/cdc/ddi-3.2/latest/profile.xml", "/profiles/cdc/ddi-3.2/" + CDC_DDI_32_LATEST + "/profile.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-3.2/latest/profile.html", "/profiles/cdc/ddi-3.2/" + CDC_DDI_32_LATEST + "/profile.html");

		registry.addRedirectViewController( "/profiles/cdc/ddi-3.3/latest/profile.xml", "/profiles/cdc/ddi-3.3/" + CDC_DDI_33_LATEST + "/profile.xml");
		registry.addRedirectViewController( "/profiles/cdc/ddi-3.3/latest/profile.html", "/profiles/cdc/ddi-3.3/" + CDC_DDI_33_LATEST + "/profile.html");

		// EQB profile redirects
		registry.addRedirectViewController( "/profiles/eqb/ddi-2.5/latest/profile.xml", "/profiles/eqb/ddi-2.5/" + EQB_DDI_25_LATEST + "/profile.xml");
		registry.addRedirectViewController( "/profiles/eqb/ddi-2.5/latest/profile.html", "/profiles/eqb/ddi-2.5/" + EQB_DDI_25_LATEST + "/profile.html");
		registry.addRedirectViewController( "/profiles/eqb/ddi-3.2/latest/profile.xml", "/profiles/eqb/ddi-3.2/" + EQB_DDI_32_LATEST + "/profile.xml");
		registry.addRedirectViewController( "/profiles/eqb/ddi-3.2/latest/profile.html", "/profiles/eqb/ddi-3.2/" + EQB_DDI_32_LATEST + "/profile.html");
	}

	@Override
	public void extendHandlerExceptionResolvers( List<HandlerExceptionResolver> resolvers )
	{
		ExceptionHandlerExceptionResolver defaultResolver = (ExceptionHandlerExceptionResolver) resolvers.stream()
				.filter( ExceptionHandlerExceptionResolver.class::isInstance ).findAny()
				.orElseThrow( () -> new IllegalStateException(
						"No registered " + ExceptionHandlerExceptionResolver.class.getSimpleName() + " found." ) );
		var resolver = new ResourceExceptionHandlerExceptionResolver();
		resolver.setApplicationContext( defaultResolver.getApplicationContext() );
		resolver.setContentNegotiationManager( defaultResolver.getContentNegotiationManager() );
		resolver.setCustomArgumentResolvers( defaultResolver.getCustomArgumentResolvers() );
		resolver.setCustomReturnValueHandlers( defaultResolver.getCustomReturnValueHandlers() );
		resolver.afterPropertiesSet();

		var returnValueHandlers = defaultResolver.getReturnValueHandlers();
		assert returnValueHandlers != null;
		resolver.setReturnValueHandlers( returnValueHandlers.getHandlers() );

		var argumentResolvers = defaultResolver.getArgumentResolvers();
		assert argumentResolvers != null;
		resolver.setArgumentResolvers( argumentResolvers.getResolvers() );

		resolvers.add( resolver );
	}

	@ParametersAreNonnullByDefault
	private static class ResourceExceptionHandlerExceptionResolver extends ExceptionHandlerExceptionResolver
	{
		/**
		 * Resolve exceptions that come from an instance of {@link ResourceHttpRequestHandler} by delegating to
		 * {@link AbstractHandlerMethodExceptionResolver#doResolveException(HttpServletRequest, HttpServletResponse, Object, Exception)}.
		 */
		@Override
		public ModelAndView resolveException(
				HttpServletRequest request,
				HttpServletResponse response,
				@Nullable Object handler,
				Exception ex )
		{
			if ( handler instanceof ResourceHttpRequestHandler )
			{
				return doResolveException( request, response, null, ex );
			}
			return null;
		}
	}
}
