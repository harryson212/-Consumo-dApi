package com.example.apighibli.ui.viewmodel;

import com.example.apighibli.domain.usecase.GetFilmsUseCase;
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
public final class FilmViewModel_Factory implements Factory<FilmViewModel> {
  private final Provider<GetFilmsUseCase> getFilmsUseCaseProvider;

  public FilmViewModel_Factory(Provider<GetFilmsUseCase> getFilmsUseCaseProvider) {
    this.getFilmsUseCaseProvider = getFilmsUseCaseProvider;
  }

  @Override
  public FilmViewModel get() {
    return newInstance(getFilmsUseCaseProvider.get());
  }

  public static FilmViewModel_Factory create(Provider<GetFilmsUseCase> getFilmsUseCaseProvider) {
    return new FilmViewModel_Factory(getFilmsUseCaseProvider);
  }

  public static FilmViewModel newInstance(GetFilmsUseCase getFilmsUseCase) {
    return new FilmViewModel(getFilmsUseCase);
  }
}
