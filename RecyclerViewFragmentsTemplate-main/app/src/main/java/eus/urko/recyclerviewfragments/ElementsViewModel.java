package eus.urko.recyclerviewfragments;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class ElementsViewModel extends AndroidViewModel {

    ElementsRepository elementsRepository;
    MutableLiveData<List<Element>> listElementsMutableLiveData = new MutableLiveData<>();
    MutableLiveData<Element> elementSelected = new MutableLiveData<>();

    // Constructor del ViewModel: se ejecuta cuando la UI crea este ViewModel

    public ElementsViewModel(@NonNull Application application) {
        super(application);
        // Crea una nueva instancia del repositorio.
        // El repositorio inicializa una lista con todos los elementos por defecto.
        elementsRepository = new ElementsRepository();
        //  Carga esa lista inicial en el MutableLiveData.
        // Así la UI puede observarla y mostrar los datos al arrancar la app.
        listElementsMutableLiveData.setValue(elementsRepository.get());
    }

    //  Devuelve la lista observable (LiveData) a la UI.
    // El Fragment o Activity podrá observar los cambios con "observe()".

    MutableLiveData<List<Element>> get(){
        return listElementsMutableLiveData;
    }

    //  Inserta un nuevo elemento en la lista.
    // Llama al método insert() del repositorio y actualiza el LiveData cuando termina.
    void add(Element element){
        elementsRepository.insert(element, new ElementsRepository.Callback() {
            public void whenFinish(List<Element> elements) {
                // Cuando el repositorio termina de insertar, actualiza el LiveData.
                // Esto notifica automáticamente a la UI para que se refresque.
                listElementsMutableLiveData.setValue(elements);
            }
        });
    }

    //  Elimina un elemento de la lista.
    // Llama al método delete() del repositorio y actualiza el LiveData.
    void delete(Element element){
        elementsRepository.delete(element, new ElementsRepository.Callback() {
            @Override
            public void whenFinish(List<Element> elements) {
                listElementsMutableLiveData.setValue(elements);
            }
        });
    }

    // Actualiza la puntuación (rating) de un elemento.
    // Llama al método update() del repositorio y actualiza el LiveData.

    void update(Element element, float rating){
        elementsRepository.update(element, rating, new ElementsRepository.Callback() {
            @Override
            public void whenFinish(List<Element> elements) {
                // Actualiza el LiveData con la lista después del cambio.
                listElementsMutableLiveData.setValue(elements);
            }
        });
    }
}
