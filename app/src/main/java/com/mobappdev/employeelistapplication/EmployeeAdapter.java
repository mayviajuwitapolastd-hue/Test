package com.mobappdev.employeelistapplication;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.ViewHolder> {

    private List<EmployeeModel> employee;
    private Context context;
    private DBHelper dbHelper;

    public EmployeeAdapter(List<EmployeeModel> employee, Context context) {
        this.employee = employee;
        this.context = context;
        dbHelper = new DBHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(parent.getContext());
        View view = layoutInflater.inflate(R.layout.employee_item_list, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, @SuppressLint("RecyclerView") final int position) {
        final EmployeeModel employeeModel = employee.get(position);

        holder.textViewID.setText("ID: " + employeeModel.getId());
        holder.editTextName.setText(employeeModel.getName());
        holder.editTextEmail.setText(employeeModel.getEmail());
        holder.editTextPhone.setText(employeeModel.getPhone());
        holder.editTextAddress.setText(employeeModel.getAddress());

        // AKSI EDIT/UPDATE
        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String strName = holder.editTextName.getText().toString();
                String strEmail = holder.editTextEmail.getText().toString();
                String strPhone = holder.editTextPhone.getText().toString();
                String strAddress = holder.editTextAddress.getText().toString();

                dbHelper.updateEmployee(new EmployeeModel(employeeModel.getId(), strName, strEmail, strPhone, strAddress));
                Toast.makeText(context, "Update Successful", Toast.LENGTH_SHORT).show();

                notifyDataSetChanged();
                ((Activity) context).finish();
                context.startActivity(((Activity) context).getIntent());
            }
        });

        // AKSI DELETE
        holder.btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dbHelper.deleteEmployee(employeeModel.getId());
                employee.remove(position);
                notifyDataSetChanged();
                Toast.makeText(context, "Deleted Successfully", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return employee.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textViewID;
        EditText editTextName, editTextEmail, editTextPhone, editTextAddress;
        Button btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textViewID = itemView.findViewById(R.id.textViewID);
            editTextName = itemView.findViewById(R.id.editTextName);
            editTextEmail = itemView.findViewById(R.id.editTextEmail);
            editTextPhone = itemView.findViewById(R.id.editTextPhone);
            editTextAddress = itemView.findViewById(R.id.editTextAddress);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
