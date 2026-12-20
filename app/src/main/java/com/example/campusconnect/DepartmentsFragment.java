package com.example.campusconnect;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DepartmentsFragment extends Fragment {

    private String[] names;
    private String[] hods;
    private String[] rooms;
    private String[] phones;
    private String[] programs;
    private String[] descriptions;
    private String[] urls;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_departments, container, false);

        Resources res = getResources();
        names = res.getStringArray(R.array.dept_names);
        hods = res.getStringArray(R.array.dept_hods);
        rooms = res.getStringArray(R.array.dept_rooms);
        phones = res.getStringArray(R.array.dept_phones);
        programs = res.getStringArray(R.array.dept_programs);
        descriptions = res.getStringArray(R.array.dept_descriptions);
        urls = res.getStringArray(R.array.dept_urls);

        ListView lvDepartments = view.findViewById(R.id.lvDepartments);
        lvDepartments.setAdapter(new DepartmentAdapter(inflater));

        lvDepartments.setOnItemClickListener((parent, itemView, position, id) -> {
            Intent intent = new Intent(requireContext(), DepartmentDetailActivity.class);
            intent.putExtra(DepartmentDetailActivity.EXTRA_NAME, names[position]);
            intent.putExtra(DepartmentDetailActivity.EXTRA_HOD, hods[position]);
            intent.putExtra(DepartmentDetailActivity.EXTRA_ROOM, rooms[position]);
            intent.putExtra(DepartmentDetailActivity.EXTRA_PHONE, phones[position]);
            intent.putExtra(DepartmentDetailActivity.EXTRA_PROGRAMS, programs[position]);
            intent.putExtra(DepartmentDetailActivity.EXTRA_DESCRIPTION, descriptions[position]);
            intent.putExtra(DepartmentDetailActivity.EXTRA_URL, urls[position]);
            startActivity(intent);
        });

        return view;
    }

    private class DepartmentAdapter extends BaseAdapter {
        private final LayoutInflater inflater;

        DepartmentAdapter(LayoutInflater inflater) {
            this.inflater = inflater;
        }

        @Override
        public int getCount() {
            return names.length;
        }

        @Override
        public Object getItem(int position) {
            return names[position];
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            View row = convertView;
            if (row == null) {
                row = inflater.inflate(R.layout.item_department, parent, false);
            }

            ImageView ivIcon = row.findViewById(R.id.ivDeptIcon);
            TextView tvName = row.findViewById(R.id.tvDeptName);
            TextView tvHod = row.findViewById(R.id.tvDeptHod);

            ivIcon.setImageResource(android.R.drawable.ic_menu_agenda);
            tvName.setText(names[position]);
            tvHod.setText(getString(R.string.label_hod) + " " + hods[position]);

            return row;
        }
    }
}