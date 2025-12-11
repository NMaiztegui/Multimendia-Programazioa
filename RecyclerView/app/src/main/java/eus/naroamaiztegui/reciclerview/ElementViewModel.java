package eus.naroamaiztegui.reciclerview;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.List;

public class ElementViewModel extends AndroidViewModel {

    ElementRepository elementRepository;
    MutableLiveData<List<Element>> listElementsMutableLiveData = new MutableLiveData<>();
    MutableLiveData<Element> elementSelected = new MutableLiveData<>();



    public ElementViewModel(@NonNull Application application) {
        super(application);

        elementRepository = new ElementRepository();
        listElementsMutableLiveData.setValue(elementRepository.get());

    }

    MutableLiveData<List<Element>> get(){
        return listElementsMutableLiveData;
    }

    void add(Element element){
        elementRepository.insert(element, new ElementRepository.Callback() {
            public void whenFinish(List<Element> elements) {
                listElementsMutableLiveData.setValue(elements);}
        });
    }
}
