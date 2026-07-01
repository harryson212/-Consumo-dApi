package com.example.apighibli.data.repository;

import com.example.apighibli.data.remote.api.FilmApiService;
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
public final class FilmRepositoryImpl_Factory implements Factory<FilmRepositoryImpl> {
  private final Provider<FilmApiService> apiProvider;

  public FilmRepositoryImpl_Factory(Provider<FilmApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public FilmRepositoryImpl get() {
    return newInstance(apiProvider.get());
  }

  public static FilmRepositoryImpl_Factory create(Provider<FilmApiService> apiProvider) {
    return new FilmRepositoryImpl_Factory(apiProvider);
  }

  public static FilmRepositoryImpl newInstance(FilmApiService api) {
    return new FilmRepositoryImpl(api);
  }
}
