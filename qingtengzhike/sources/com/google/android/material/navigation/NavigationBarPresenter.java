package com.google.android.material.navigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.view.menu.C0168g;
import androidx.appcompat.view.menu.C0170i;
import androidx.appcompat.view.menu.InterfaceC0174m;
import androidx.appcompat.view.menu.SubMenuC0179r;
import com.google.android.material.badge.C1542b;
import com.google.android.material.internal.ParcelableSparseArray;

/* loaded from: classes.dex */
public class NavigationBarPresenter implements InterfaceC0174m {

    /* renamed from: c */
    private C0168g f8227c;

    /* renamed from: f */
    private NavigationBarMenuView f8228f;

    /* renamed from: g */
    private boolean f8229g = false;

    /* renamed from: h */
    private int f8230h;

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1726a();

        /* renamed from: c */
        int f8231c;

        /* renamed from: f */
        ParcelableSparseArray f8232f;

        /* renamed from: com.google.android.material.navigation.NavigationBarPresenter$SavedState$a */
        class C1726a implements Parcelable.Creator<SavedState> {
            C1726a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f8231c = parcel.readInt();
            this.f8232f = (ParcelableSparseArray) parcel.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f8231c);
            parcel.writeParcelable(this.f8232f, 0);
        }
    }

    /* renamed from: a */
    public void m9947a(int i6) {
        this.f8230h = i6;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: b */
    public void mo632b(C0168g c0168g, boolean z5) {
    }

    /* renamed from: c */
    public void m9948c(NavigationBarMenuView navigationBarMenuView) {
        this.f8228f = navigationBarMenuView;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: d */
    public void mo634d(Context context, C0168g c0168g) {
        this.f8227c = c0168g;
        this.f8228f.mo620b(c0168g);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: e */
    public void mo662e(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f8228f.m9945l(savedState.f8231c);
            this.f8228f.m9944k(C1542b.m8609b(this.f8228f.getContext(), savedState.f8232f));
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: f */
    public boolean mo635f(SubMenuC0179r subMenuC0179r) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: g */
    public void mo636g(boolean z5) {
        if (this.f8229g) {
            return;
        }
        if (z5) {
            this.f8228f.m9941d();
        } else {
            this.f8228f.m9946m();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    public int getId() {
        return this.f8230h;
    }

    /* renamed from: h */
    public void m9949h(boolean z5) {
        this.f8229g = z5;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: i */
    public boolean mo664i() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: j */
    public Parcelable mo665j() {
        SavedState savedState = new SavedState();
        savedState.f8231c = this.f8228f.getSelectedItemId();
        savedState.f8232f = C1542b.m8610c(this.f8228f.getBadgeDrawables());
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: k */
    public boolean mo638k(C0168g c0168g, C0170i c0170i) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0174m
    /* renamed from: l */
    public boolean mo639l(C0168g c0168g, C0170i c0170i) {
        return false;
    }
}
