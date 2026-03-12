/*
 * <<
 *  Davinci
 *  ==
 *  Copyright (C) 2016 - 2020 EDP
 *  ==
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *        http://www.apache.org/licenses/LICENSE-2.0
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 *  >>
 *
 */

package dataunity.server.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfiguration {

//    @Autowired
//    private TypeNameExtractor nameExtractor;

//    @Autowired
//    private TypeResolver typeResolver;
//
//    @Bean
//    public Docket createRestApi() {
//
//        List<ResponseMessage> responseMessageList = new ArrayList<>();
//        return new Docket(DocumentationType.SWAGGER_2)
//            .globalResponseMessage(RequestMethod.GET, responseMessageList)
//            .globalResponseMessage(RequestMethod.POST, responseMessageList)
//            .globalResponseMessage(RequestMethod.PUT, responseMessageList)
//            .globalResponseMessage(RequestMethod.DELETE, responseMessageList)
//            .apiInfo(apiInfo()).ignoredParameterTypes(Exception.class)
//            .select()
//            .apis(RequestHandlerSelectors.basePackage("dataunity"))
//            .paths(PathSelectors.any())
//            .build()
//            .securitySchemes(Lists.newArrayList(apiKey()));
//    }

//    @Bean
//    public OperationBuilderPlugin operationBuilderPlugin() {
//        return new OperationBuilderPlugin() {
//
//            @Override
//            public void apply(OperationContext context) {
//                ResolvedType returnType = context.getReturnType();
//                returnType = context.alternateFor(returnType);
//                ParameterizedType parameterize = TypeUtils.parameterize(ResponseData.class, returnType);
//                returnType = typeResolver.resolve(parameterize);
//                ModelContext modelContext = ModelContext.returnValue(returnType, context.getDocumentationType(), context.getAlternateTypeProvider(), context.getGenericsNamingStrategy(), context.getIgnorableParameterTypes());
//                context.operationBuilder().responseModel(ResolvedTypes.modelRefFactory(modelContext, SwaggerConfiguration.this.nameExtractor).apply(returnType));
//            }
//
//            @Override
//            public boolean supports(DocumentationType documentationType) {
//                return true;
//            }
//        };
//    }
//
//    private ApiInfo apiInfo() {
//        return new ApiInfoBuilder()
//            .title("dataunity api")
//            .version("1.0")
//            .build();
//    }
//
//    private ApiKey apiKey() {
//        return new ApiKey("Authorization", "Authorization", "header");
//    }
//

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info().title("API Documentation")
                .description("API documentation for the application")
                .version("v1.0.0"));
    }

    @Bean
    public GroupedOpenApi publicApi() {
        return GroupedOpenApi.builder()
            .group("public")
            .pathsToMatch("/**")
            .build();
    }

}
