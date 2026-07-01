package com.example.apighibli.di;

import com.example.apighibli.data.remote.api.FilmApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import retrofit2.Retrofit;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NetworkModule_ProvideFilmApiServiceFactory implements Factory<FilmApiService> {
  private final Provider<Retrofit> retrofitProvider;

  public NetworkModule_ProvideFilmApiServiceFactory(Provider<Retrofit> retrofitProvider) {
    this.retrofitProvider = retrofitProvider;
  }

  @Override
  public FilmApiService get() {
    return provideFilmApiService(retrofitProvider.get());
  }

  public static NetworkModule_ProvideFilmApiServiceFactory create(
      Provider<Retrofit> retrofitProvider) {
    return new NetworkModule_ProvideFilmApiServiceFactory(retrofitProvider);
  }

  public static FilmApiService provideFilmApiService(Retrofit retrofit) {
    return Preconditions.checkNotNullFromProvides(NetworkModule.INSTANCE.provideFilmApiService(retrofit));
  }
}
