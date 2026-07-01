package com.example.apighibli.domain.usecase;

import com.example.apighibli.domain.repository.FilmRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class GetFilmsUseCase_Factory implements Factory<GetFilmsUseCase> {
  private final Provider<FilmRepository> repositoryProvider;

  public GetFilmsUseCase_Factory(Provider<FilmRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public GetFilmsUseCase get() {
    return newInstance(repositoryProvider.get());
  }

  public static GetFilmsUseCase_Factory create(Provider<FilmRepository> repositoryProvider) {
    return new GetFilmsUseCase_Factory(repositoryProvider);
  }

  public static GetFilmsUseCase newInstance(FilmRepository repository) {
    return new GetFilmsUseCase(repository);
  }
}
